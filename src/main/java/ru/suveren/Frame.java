package ru.suveren;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Arrays;
import java.util.Random;

@Component
public class Frame extends JFrame {

    public JButton getButtonStart() {
        return buttonStart;
    }
    public JButton getButtonRefresh() {
        return buttonRefresh;
    }

    @Autowired
    public void setLife(Life life) {
        this.life = life;
    }
    private Life life;
    static final int SIZE = 130;
    private Timer timer;
    private JPanel panel;
    private JFrame jFrame;
    private JButton buttonStart;
    private JButton buttonRefresh;
    private JButton buttonExit;
    private JButton buttonRandom;
    private JLabel jLabel;
    private JLabel jLabelArrow;
    protected JPanel[][] jPanelArray = new JPanel[SIZE][SIZE];
    static final private int RANDOM_PERCENT = 10;

    @PostConstruct
    public void init(){
        jFrame = new JFrame();
        panel = new JPanel();

        buttonRefresh = new JButton("Refresh");
        buttonStart = new JButton("Start");
        buttonExit = new JButton("Exit");
        buttonRandom = new JButton("Random");
        jLabelArrow = new JLabel("<----------------");
        jLabel = new JLabel("нарисуй мышкой");

        for (int i = 0, x = 0, y = 0; i < jPanelArray.length; i++, x += 4) {
            for (int j = 0; j < jPanelArray[i].length; j++, y += 4) {
                jPanelArray[i][j] = new JPanel();
                jPanelArray[i][j].setVisible(true);
                jPanelArray[i][j].setBounds(x, y, 3, 3);
                jPanelArray[i][j].setBackground(Color.BLACK);
                panel.add(jPanelArray[i][j]);
            }
            y = 0;
        }

        timer = new Timer(100, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                life.evolution();
            }
        });
    }

    protected void created() {

        jFrame.setTitle("Игра Жизнь");
        jFrame.setResizable(false);
        jFrame.setSize(706, 557);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jFrame.setLocationRelativeTo(null);

        panel.setBackground(Color.BLACK);
        panel.setLayout(null);
        panel.setVisible(true);
        panel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if ((JPanel) e.getSource() != null) {
                    int x = e.getX() / 4;
                    int y = e.getY() / 4;
                    if (x < SIZE && y < SIZE && x > 0 && y > 0) {
                        jPanelArray[x][y].setBackground(Color.BLUE);
                    }
                }
            }
        });
        panel.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if ((JPanel) e.getSource() != null) {
                    int x = e.getX() / 4;
                    int y = e.getY() / 4;
                    if (x < SIZE && y < SIZE && x > 0 && y > 0) {
                        jPanelArray[x][y].setBackground(Color.BLUE);
                    }
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                if ((JPanel) e.getSource() != null) {
                    int x = e.getX() / 4;
                    int y = e.getY() / 4;
                    if (x < SIZE && y < SIZE && x > 0 && y > 0) {
                        jPanelArray[x][y].setBackground(Color.BLUE);
                    }
                }
            }
        });
        jFrame.add(panel);

        buttonStart.setVisible(true);
        buttonRefresh.setVisible(true);
        buttonRefresh.setEnabled(false);
        buttonExit.setVisible(true);
        buttonRandom.setVisible(true);

        buttonRefresh.setBounds(560, 180, 80, 25);
        buttonStart.setBounds(560, 230, 80, 25);
        buttonExit.setBounds(560, 400, 80, 25);
        buttonRandom.setBounds(560, 300, 83, 25);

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

        jLabelArrow.setVisible(true);
        jLabelArrow.setBounds(520, 90, 180, 10);
        jLabelArrow.setFont(new Font("Verdana", Font.PLAIN, 15));
        panel.add(jLabelArrow);

        jLabel.setVisible(true);
        jLabel.setBounds(520, 100, 180, 35);
        jLabel.setFont(new Font("Verdana", Font.PLAIN, 15));
        panel.add(jLabel);

        jFrame.setVisible(true);
    }

    private void eventButtonRefresh() {
        buttonRandom.setEnabled(true);
        buttonStart.setEnabled(true);
        timer.stop();
        Arrays.stream(jPanelArray)
                .flatMap(Arrays::stream)
                .forEach(x -> x.setBackground(Color.BLACK));
    }

    private void eventButtonStart() {
        buttonRandom.setEnabled(false);
        timer.start();

    }

    private void eventButtonRandom() {
        for (int i = 0; i < (SIZE * SIZE * RANDOM_PERCENT) / 100; i++) {
            Random r = new Random();
            int random1 = r.nextInt(SIZE - 1) + 1;
            int random2 = r.nextInt(SIZE - 1) + 1;
            jPanelArray[random1][random2].setBackground(Color.BLUE);
        }
    }


    private void eventButtonExit() {
        System.exit(0);
    }
}

