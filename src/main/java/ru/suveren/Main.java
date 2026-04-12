package ru.suveren;

import java.awt.*;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Точка входа приложения «Игра Жизнь» Конвея.
 * Инициализирует GUI и модель симуляции в потоке EDT.
 *
 * @author suveren
 * @version 0.0.1
 */
public class Main {

    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());

    /**
     * Главный метод приложения.
     * Создаёт и запускает графический интерфейс в потоке EDT.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        LOGGER.log(Level.INFO, "Запуск Conway''s Game of Life (Java {0}, OS: {1})",
                new Object[]{System.getProperty("java.version"), System.getProperty("os.name")});

        EventQueue.invokeLater(() -> {
            try {
                Frame frame = new Frame();
                Life life = new Life(Frame.SIZE, frame::repaint);
                frame.setLife(life);
                frame.start();
                LOGGER.log(Level.INFO, "GUI инициализирован, симуляция запущена");
            } catch (Exception e) {
                LOGGER.log(Level.SEVERE, "Ошибка при запуске приложения", e);
                System.exit(1);
            }
        });
    }
}
