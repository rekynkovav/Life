package ru.suveren;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

public class Frame extends JFrame {

//    ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//    Life life = context.getBean("life", Life.class);

    Life life;
    private Timer timer;
    private JPanel panel;
    private JFrame jFrame;
    private JButton buttonStart;
    private JButton buttonRefresh;
    private JButton buttonExit;
    private JButton buttonRandom;
    private JLabel jLabel;
    private JLabel jLabelArrow;
    protected static JPanel[][] jPanelArray = new JPanel[Life.SIZE][Life.SIZE];
    static final private int RANDOM_PERCENT = 10;

    protected void created() {
        jFrame  = new JFrame();
        jFrame.setTitle("Игра Жизнь");
        jFrame.setResizable(false);
        jFrame.setSize(706, 557);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setLocationRelativeTo(null);

        panel = new JPanel();
        panel.setBackground(Color.BLACK);
        panel.setLayout(null);
        panel.setVisible(true);
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if ((JPanel) e.getSource() != null) {
                    jPanelArray[e.getX() / 4][e.getY() / 4].setBackground(Color.BLUE);
                }
            }
        });
        panel.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if ((JPanel) e.getSource() != null) {
                    jPanelArray[e.getX() / 4][e.getY() / 4].setBackground(Color.BLUE);
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if ((JPanel) e.getSource() != null) {
                    jPanelArray[e.getX() / 4][e.getY() / 4].setBackground(Color.BLUE);
                }
            }
        });
        jFrame.add(panel);

        for (int i = 0, x = 0, y = 0; i < jPanelArray.length; i++, x += 4) {
            for (int j = 0; j < jPanelArray[i].length; j++, y += 4) {
                jPanelArray[i][j] = new JPanel();
                jPanelArray[i][j].setVisible(true);
                jPanelArray[i][j].setBounds(x, y, 4, 4);
                jPanelArray[i][j].setBackground(Color.BLACK);
                panel.add(jPanelArray[i][j]);
            }
            y = 0;
        }

        buttonRefresh = new JButton("Refresh");
        buttonStart = new JButton("Start");
        buttonExit = new JButton("Exit");
        buttonRandom = new JButton("Random");

        buttonStart.setVisible(true);
        buttonRefresh.setVisible(true);
        buttonExit.setVisible(true);
        buttonRandom.setVisible(true);

        buttonRefresh.setBounds(560, 180, 80, 35);
        buttonStart.setBounds(560, 250, 80, 35);
        buttonExit.setBounds(560, 420, 80, 35);
        buttonRandom.setBounds(560,320,80, 35);

        buttonStart.setBackground(Color.cyan);
        buttonRefresh.setBackground(Color.cyan);
        buttonExit.setBackground(Color.cyan);
        buttonRandom.setBackground(Color.cyan);

        buttonRefresh.addActionListener(e -> {
            eventButtonRefresh();
        });
        buttonStart.addActionListener(e -> {
            eventButtonStart();
        });
        buttonExit.addActionListener(e -> {
            eventButtonExit();
        });
        buttonRandom.addActionListener(e -> {
            eventButtonRandom();
        });

        panel.add(buttonRefresh);
        panel.add(buttonStart);
        panel.add(buttonExit);
        panel.add(buttonRandom);

        jLabelArrow = new JLabel("<----------------");
        jLabelArrow.setVisible(true);
        jLabelArrow.setBounds(520,90,180,10);
        jLabelArrow.setFont(new Font("Verdana", Font.PLAIN, 15));
        panel.add(jLabelArrow);

        jLabel = new JLabel("нарисуй мышкой");
        jLabel.setVisible(true);
        jLabel.setBounds(520,100,180,35);
        jLabel.setFont(new Font("Verdana", Font.PLAIN, 15));
        panel.add(jLabel);

        jFrame.setVisible(true);

        timer = new Timer(100, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                life.evolution();
            }
        });
    }

    private void eventButtonRefresh() {
        timer.stop();
        for (int i = 0; i < jPanelArray.length; i++) {
            for (int j = 0; j < jPanelArray[i].length; j++) {
                jPanelArray[i][j].setBackground(Color.BLACK);
            }
        }
    }

    private void eventButtonRandom() {
        for (int i = 0; i < (Life.SIZE * Life.SIZE * RANDOM_PERCENT) / 100 ; i++) {
            Random r = new Random();
            int random1 = r.nextInt(Life.SIZE - 1) + 1;
            int random2 = r.nextInt(Life.SIZE - 1) + 1;
            jPanelArray[random1][random2].setBackground(Color.BLUE);
        }
    }


    private void eventButtonStart() {
        timer.start();
    }

    private void eventButtonExit() {
        System.exit(0);
    }
}

