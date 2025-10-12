package ru.suveren;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;

@Service
public class Life {

    static final int SIZE = 130;
    private static byte lifeCount = 0;
    private static int[][] tempArray;

    private static void setLifeCount(int i, int j) {
        // верхняя граница горизонт
        if (i == 0 && j > 0 && j < SIZE - 1) {
            if (Frame.jPanelArray[i][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + SIZE - 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + SIZE - 1][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + SIZE - 1][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            return;
        }
        // верхний правый угол
        if (i == 0 && j == SIZE - 1) {
            if (Frame.jPanelArray[i][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + SIZE - 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + SIZE - 1][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + SIZE - 1][j - SIZE + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i][j - SIZE + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j - SIZE + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            return;
        }

        // правая граница вертикаль
        if (i > 1 && i < SIZE - 1 && j == SIZE - 1) {
            if (Frame.jPanelArray[i - 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j - SIZE + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i][j - SIZE + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j - SIZE + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            return;
        }

        // правый нижний угол
        if (i == SIZE - 1 && j == SIZE - 1) {
            if (Frame.jPanelArray[i][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - SIZE + 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - SIZE + 1][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i][j - SIZE + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j - SIZE + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - SIZE + 1][j - SIZE + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            return;
        }

        // нижний горизонт
        if (i == SIZE - 1 && j > 0 && j < SIZE - 1) {
            if (Frame.jPanelArray[i][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - SIZE + 1][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - SIZE + 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - SIZE + 1][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            return;
        }
        // нижний левый угол
        if (i == SIZE - 1 && j == 0) {
            if (Frame.jPanelArray[i - 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i][j + SIZE - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j + SIZE - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - SIZE + 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - SIZE + 1][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - SIZE + 1][j + SIZE - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            return;
        }

        //левая граница вертикаль
        if (i > 0 && j == 0 && i < SIZE - 1) {
            if (Frame.jPanelArray[i - 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i][j + SIZE - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j + SIZE - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j + SIZE - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            return;
        }
        //поле на 8 соседей
        if (i > 0 && j > 0 && i < SIZE - 1 && j < SIZE - 1) {
            if (Frame.jPanelArray[i][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i - 1][j - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            return;
        }
        // верхний левый угол
        if (i == 0 && j == 0) {
            if (Frame.jPanelArray[i][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i][j + SIZE - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + 1][j + SIZE - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + SIZE - 1][j].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + SIZE - 1][j + 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
            if (Frame.jPanelArray[i + SIZE - 1][j + SIZE - 1].getBackground() == Color.BLUE) {
                lifeCount++;
            }
        }
    }

    protected static void evolution() {
        tempArray = new int[SIZE][SIZE];

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                lifeCount = 0;
                setLifeCount(i, j);
                if (Frame.jPanelArray[i][j].getBackground() == Color.BLUE && lifeCount == 3) {
                    tempArray[i][j] = 1;
                    continue;
                }
                if (Frame.jPanelArray[i][j].getBackground() == Color.BLUE && lifeCount == 2 || lifeCount == 3) {
                    tempArray[i][j] = 1;
                    continue;
                }
                tempArray[i][j] = 0;
            }
        }

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (tempArray[i][j] == 1) {
                    Frame.jPanelArray[i][j].setBackground(Color.BLUE);
                } else {
                    Frame.jPanelArray[i][j].setBackground(Color.BLACK);
                }
            }
        }
    }
}
