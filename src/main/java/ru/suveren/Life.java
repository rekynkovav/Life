package ru.suveren;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Ядро симуляции «Игра Жизнь» Конвея.
 * <p>
 * Реализует многопоточное вычисление поколений с использованием
 * {@link CyclicBarrier} для синхронизации рабочих потоков.
 * Поле тороидальное — края соединены.
 * </p>
 *
 * @author suveren
 * @version 0.0.1
 */
public class Life {

    private static final Logger LOGGER = Logger.getLogger(Life.class.getName());

    /** Текущее состояние поля (true = живая клетка). */
    private boolean[][] cells;

    /** Буфер для вычисления следующего поколения. */
    private boolean[][] nextGen;

    /** Callback, вызываемый после завершения расчёта поколения. */
    private final Runnable onGenerationComplete;

    /** Количество рабочих потоков = число доступных процессоров. */
    private static final int THREAD_COUNT = Runtime.getRuntime().availableProcessors();

    /** Массив рабочих потоков. */
    private final Thread[] workers;

    /** Барьер синхронизации старта вычислений. */
    private final CyclicBarrier startBarrier;

    /** Барьер синхронизации завершения вычислений. */
    private final CyclicBarrier doneBarrier;

    /** Флаг работы рабочих потоков. */
    private volatile boolean running = true;

    /** Размер поля (size × size). */
    private final int size;

    /** Счётчик прошедших поколений. */
    private volatile int generationCount = 0;

    /**
     * Создаёт симуляцию заданного размера и запускает рабочие потоки.
     *
     * @param size                  размер поля (количество клеток по каждой оси)
     * @param onGenerationComplete  callback, вызываемый после каждого поколения
     */
    public Life(int size, Runnable onGenerationComplete) {
        this.size = size;
        this.onGenerationComplete = onGenerationComplete;
        cells = new boolean[size][size];
        nextGen = new boolean[size][size];

        startBarrier = new CyclicBarrier(THREAD_COUNT + 1);
        doneBarrier = new CyclicBarrier(THREAD_COUNT + 1);

        LOGGER.log(Level.INFO, "Инициализация Life: size={0}, потоков={1}",
                new Object[]{size, THREAD_COUNT});

        workers = new Thread[THREAD_COUNT];
        int rowsPerThread = size / THREAD_COUNT;

        for (int t = 0; t < THREAD_COUNT; t++) {
            final int startRow = t * rowsPerThread;
            final int endRow = (t == THREAD_COUNT - 1) ? size : (t + 1) * rowsPerThread;

            workers[t] = new Thread(() -> {
                while (running) {
                    try {
                        startBarrier.await();
                        if (!running) break;
                        computeGeneration(startRow, endRow);
                        doneBarrier.await();
                    } catch (InterruptedException | BrokenBarrierException e) {
                        break;
                    }
                }
            });
            workers[t].setDaemon(true);
            workers[t].start();
        }
    }

    /**
     * Вычисляет следующее поколение для заданного диапазона строк.
     * <p>
     * Правила: живая клетка выживает при 2–3 соседях,
     * мёртвая оживает при ровно 3 соседях.
     * </p>
     *
     * @param startRow начальный индекс строки (включительно)
     * @param endRow   конечный индекс строки (исключительно)
     */
    private void computeGeneration(int startRow, int endRow) {
        for (int i = startRow; i < endRow; i++) {
            for (int j = 0; j < size; j++) {
                int count = 0;

                int iPrev = (i == 0) ? size - 1 : i - 1;
                int iNext = (i == size - 1) ? 0 : i + 1;
                int jPrev = (j == 0) ? size - 1 : j - 1;
                int jNext = (j == size - 1) ? 0 : j + 1;

                if (cells[iPrev][jPrev]) count++;
                if (cells[iPrev][j]) count++;
                if (cells[iPrev][jNext]) count++;
                if (cells[i][jPrev]) count++;
                if (cells[i][jNext]) count++;
                if (cells[iNext][jPrev]) count++;
                if (cells[iNext][j]) count++;
                if (cells[iNext][jNext]) count++;

                nextGen[i][j] = cells[i][j] ? (count == 2 || count == 3) : (count == 3);
            }
        }
    }

    /**
     * Запускает расчёт одного поколения.
     * Синхронизируется с рабочими потоками через барьеры,
     * затем меняет массивы местами и вызывает callback.
     */
    void evolution() {
        try {
            startBarrier.await();
            doneBarrier.await();
        } catch (InterruptedException | BrokenBarrierException e) {
            Thread.currentThread().interrupt();
            LOGGER.log(Level.WARNING, "Эволюция прервана", e);
            return;
        }

        boolean[][] temp = cells;
        cells = nextGen;
        nextGen = temp;
        generationCount++;

        onGenerationComplete.run();
    }

    /**
     * Останавливает все рабочие потоки и ожидает их завершения.
     * Таймаут ожидания — 500 мс на поток.
     */
    public void shutdown() {
        LOGGER.log(Level.INFO, "Остановка рабочих потоков...");
        running = false;
        for (Thread worker : workers) {
            worker.interrupt();
        }
        for (Thread worker : workers) {
            try {
                worker.join(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        LOGGER.log(Level.INFO, "Рабочие потоки остановлены");
    }

    /**
     * Устанавливает состояние конкретной клетки.
     *
     * @param i     индекс строки (0-based)
     * @param j     индекс столбца (0-based)
     * @param alive {@code true} — сделать клетку живой, {@code false} — мёртвой
     */
    public void setCell(int i, int j, boolean alive) {
        if (i >= 0 && i < size && j >= 0 && j < size) {
            cells[i][j] = alive;
        }
    }

    /**
     * Возвращает состояние конкретной клетки.
     *
     * @param i индекс строки (0-based)
     * @param j индекс столбца (0-based)
     * @return {@code true} если клетка жива
     */
    public boolean getCell(int i, int j) {
        return cells[i][j];
    }

    /**
     * Очищает всё поле и сбрасывает счётчик поколений.
     * Оба массива ({@code cells} и {@code nextGen}) заполняются {@code false}.
     */
    public void clear() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                cells[i][j] = false;
                nextGen[i][j] = false;
            }
        }
        generationCount = 0;
    }

    /**
     * Возвращает размер поля.
     *
     * @return количество клеток по каждой оси
     */
    public int getSize() {
        return size;
    }

    /**
     * Возвращает количество живых клеток на поле.
     *
     * @return число живых клеток
     */
    public int getAliveCount() {
        int count = 0;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (cells[i][j]) count++;
            }
        }
        return count;
    }

    /**
     * Возвращает количество прошедших поколений.
     *
     * @return счётчик поколений
     */
    public int getGenerationCount() {
        return generationCount;
    }
}
