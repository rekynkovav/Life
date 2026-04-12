package ru.suveren;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.concurrent.ThreadLocalRandom;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Графический интерфейс приложения «Игра Жизнь» на базе Swing.
 * <p>
 * Отвечает за отображение поля, обработку ввода мышью
 * и управление симуляцией через кнопки Start/Stop, Refresh, Random, Info, Exit.
 * </p>
 *
 * @author suveren
 * @version 0.0.1
 */
public class Frame {

    private static final Logger LOGGER = Logger.getLogger(Frame.class.getName());

    /** Размер поля в клетках. */
    static final int SIZE = 130;

    /** Размер одной клетки в пикселях. */
    static final int CELL_SIZE = 4;

    /** Процент случайных живых клеток при рандомизации. */
    private static final int RANDOM_PERCENT = 10;

    /** Модель симуляции. */
    private Life life;

    /** Таймер, запускающий эволюцию с интервалом 100 мс. */
    private Timer timer;

    /** Холст для отрисовки поля. */
    private GameCanvas canvas;

    /** Главное окно приложения. */
    private JFrame jFrame;

    /** Кнопка запуска/остановки симуляции. */
    private JButton buttonStart;

    /** Кнопка очистки поля. */
    private JButton buttonRefresh;

    /** Кнопка выхода из приложения. */
    private JButton buttonExit;

    /** Кнопка случайного заполнения поля. */
    private JButton buttonRandom;

    /** Кнопка показа информации об игре. */
    private JButton buttonIndex;

    /** Текстовая подсказка. */
    private JLabel jLabel;

    /** Стрелка-указатель. */
    private JLabel jLabelArrow;

    /**
     * Создаёт элементы интерфейса (кнопки, метки).
     * GUI ещё не отображается — вызов {@link #start()} необходим для показа окна.
     */
    public Frame() {
        buttonRefresh = new JButton("Refresh");
        buttonStart = new JButton("Start");
        buttonExit = new JButton("Exit");
        buttonRandom = new JButton("Random");
        buttonIndex = new JButton("Info");
        jLabelArrow = new JLabel("<----------------");
        jLabel = new JLabel("нарисуй мышкой");
    }

    /**
     * Устанавливает ссылку на модель симуляции и создаёт таймер.
     *
     * @param life модель {@link Life}
     */
    public void setLife(Life life) {
        this.life = life;
        timer = new Timer(100, e -> life.evolution());
    }

    /**
     * Создаёт и отображает главное окно приложения.
     * <p>
     * Настраивает canvas, обработчики мыши для рисования клеток,
     * кнопки управления и слушатель закрытия окна.
     * </p>
     */
    void start() {
        jFrame = new JFrame();
        canvas = new GameCanvas();
        canvas.setPreferredSize(new Dimension(SIZE * CELL_SIZE, SIZE * CELL_SIZE));
        canvas.setBackground(Color.BLACK);

        jFrame.setTitle("Игра Жизнь");
        jFrame.setResizable(false);
        jFrame.setSize(706, 557);
        jFrame.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        jFrame.setLocationRelativeTo(null);
        jFrame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                shutdownAndClose();
            }
        });

        LOGGER.log(Level.INFO, "Окно создано, размер={0}x{1}",
                new Object[]{jFrame.getWidth(), jFrame.getHeight()});

        canvas.setLayout(null);
        canvas.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x = e.getX() / CELL_SIZE;
                int y = e.getY() / CELL_SIZE;
                if (x < SIZE && y < SIZE && x >= 0 && y >= 0) {
                    life.setCell(x, y, true);
                    canvas.repaint();
                }
            }
        });
        canvas.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                int x = e.getX() / CELL_SIZE;
                int y = e.getY() / CELL_SIZE;
                if (x < SIZE && y < SIZE && x >= 0 && y >= 0) {
                    life.setCell(x, y, true);
                    canvas.repaint();
                }
            }
        });
        jFrame.add(canvas);

        buttonStart.setVisible(true);
        buttonRefresh.setVisible(true);
        buttonExit.setVisible(true);
        buttonRandom.setVisible(true);
        buttonIndex.setVisible(true);

        buttonRefresh.setBounds(560, 180, 80, 25);
        buttonStart.setBounds(560, 230, 80, 25);
        buttonExit.setBounds(560, 400, 80, 25);
        buttonRandom.setBounds(560, 300, 83, 25);
        buttonIndex.setBounds(560, 350, 83, 25);

        buttonStart.setBackground(Color.cyan);
        buttonRefresh.setBackground(Color.cyan);
        buttonExit.setBackground(Color.cyan);
        buttonRandom.setBackground(Color.cyan);
        buttonIndex.setBackground(Color.cyan);

        buttonRefresh.addActionListener(e -> eventButtonRefresh());
        buttonStart.addActionListener(e -> eventButtonStart());
        buttonExit.addActionListener(e -> eventButtonExit());
        buttonRandom.addActionListener(e -> eventButtonRandom());
        buttonIndex.addActionListener(e -> eventButtonIndex());

        canvas.add(buttonRefresh);
        canvas.add(buttonStart);
        canvas.add(buttonExit);
        canvas.add(buttonRandom);
        canvas.add(buttonIndex);

        jLabelArrow.setVisible(true);
        jLabelArrow.setBounds(520, 90, 180, 10);
        jLabelArrow.setFont(new Font("Verdana", Font.PLAIN, 15));
        canvas.add(jLabelArrow);

        jLabel.setVisible(true);
        jLabel.setBounds(520, 100, 180, 35);
        jLabel.setFont(new Font("Verdana", Font.PLAIN, 15));
        canvas.add(jLabel);

        jFrame.setVisible(true);
    }

    /**
     * Холст для отрисовки игрового поля.
     * Каждая живая клетка рисуется синим квадратом, мёртвая — чёрным.
     */
    class GameCanvas extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            for (int i = 0; i < SIZE; i++) {
                for (int j = 0; j < SIZE; j++) {
                    g.setColor(life.getCell(i, j) ? Color.BLUE : Color.BLACK);
                    g.fillRect(i * CELL_SIZE, j * CELL_SIZE, CELL_SIZE - 1, CELL_SIZE - 1);
                }
            }
        }
    }

    /**
     * Показывает модальное диалоговое окно с правилами игры
     * и текущей статистикой (поколения, живые клетки).
     */
    private void eventButtonIndex() {
        String message = String.format(
            "«Игра Жизнь» — Джон Конвей, 1970\n\n" +
            "Правила:\n" +
            "• Мёртвая клетка с 3 живыми соседями оживает\n" +
            "• Живая клетка с 2–3 соседями выживает\n" +
            "• В остальных случаях клетка умирает\n\n" +
            "Поле: %d × %d\n" +
            "Поколений прошло: %d\n" +
            "Живых клеток: %d",
            SIZE, SIZE,
            life.getGenerationCount(),
            life.getAliveCount()
        );
        JOptionPane.showMessageDialog(jFrame, message, "О игре", JOptionPane.INFORMATION_MESSAGE);
    }

    /**
     * Останавливает таймер, очищает поле и сбрасывает кнопку Start.
     */
    private void eventButtonRefresh() {
        LOGGER.log(Level.INFO, "Refresh: очистка поля");
        buttonRandom.setEnabled(true);
        timer.stop();
        life.clear();
        resetStartButton();
        canvas.repaint();
    }

    /**
     * Переключает симуляцию: запуск ↔ остановка.
     * При запуске кнопка становится красной с текстом "Stop",
     * при остановке — голубой с текстом "Start".
     */
    private void eventButtonStart() {
        if (timer.isRunning()) {
            timer.stop();
            buttonStart.setText("Start");
            buttonStart.setBackground(Color.cyan);
            buttonRandom.setEnabled(true);
            LOGGER.log(Level.INFO, "Симуляция остановлена");
        } else {
            timer.start();
            buttonStart.setText("Stop");
            buttonStart.setBackground(Color.RED);
            buttonRandom.setEnabled(false);
            LOGGER.log(Level.INFO, "Симуляция запущена");
        }
    }

    /**
     * Возвращает кнопку Start в начальное состояние (текст "Start", голубой фон).
     */
    private void resetStartButton() {
        buttonStart.setText("Start");
        buttonStart.setBackground(Color.cyan);
    }

    /**
     * Случайным образом заполняет ~10% клеток на поле.
     */
    private void eventButtonRandom() {
        for (int i = 0; i < (SIZE * SIZE * RANDOM_PERCENT) / 100; i++) {
            int random1 = ThreadLocalRandom.current().nextInt(SIZE);
            int random2 = ThreadLocalRandom.current().nextInt(SIZE);
            life.setCell(random1, random2, true);
        }
        canvas.repaint();
    }

    /**
     * Корректно завершает работу приложения: останавливает таймер,
     * останавливает рабочие потоки и закрывает окно.
     */
    private void eventButtonExit() {
        shutdownAndClose();
    }

    /**
     * Выполняет корректное завершение: остановка таймера,
     * graceful shutdown модели, закрытие окна.
     */
    private void shutdownAndClose() {
        LOGGER.log(Level.INFO, "Корректное завершение работы...");
        timer.stop();
        life.shutdown();
        jFrame.dispose();
        LOGGER.log(Level.INFO, "Приложение закрыто");
    }

    /**
     * Делегирует перерисовку canvas'у.
     * Вызывается моделью после каждого поколения.
     */
    public void repaint() {
        if (canvas != null) {
            canvas.repaint();
        }
    }
}
