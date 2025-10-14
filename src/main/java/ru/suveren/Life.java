package ru.suveren;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.awt.*;

import static ru.suveren.Frame.SIZE;

@Component
public class Life {

    @Autowired
    public void setFrame(Frame frame) {
        this.frame = frame;
    }

    Frame frame;
    private byte lifeCount = 0;

    private void setLifeCount(int i, int j) {
        lifeCount = 0;

        for (int ii = -1; ii <= 1; ii++) {
            for (int jj = -1; jj <= 1; jj++) {
                if (ii == 0 && jj == 0) continue;
                int neighborI = (i + ii + SIZE) % SIZE;
                int neighborJ = (j + jj + SIZE) % SIZE;
                if (frame.jPanelArray[neighborI][neighborJ].getBackground() == Color.BLUE) {
                    lifeCount++;
                }
            }
        }
    }

    protected void evolution() {

        frame.getButtonRefresh().setEnabled(true);
        int[][] tempArray = new int[SIZE][SIZE];
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                setLifeCount(i, j);
                if (frame.jPanelArray[i][j].getBackground() == Color.BLACK && lifeCount == 3) {
                    tempArray[i][j] = 1;
                    continue;
                }
                if (frame.jPanelArray[i][j].getBackground() == Color.BLUE && lifeCount == 2 || lifeCount == 3) {
                    tempArray[i][j] = 1;
                    continue;
                }
                tempArray[i][j] = 0;
            }
        }
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (tempArray[i][j] == 1) {
                    frame.jPanelArray[i][j].setBackground(Color.BLUE);
                } else {
                    frame.jPanelArray[i][j].setBackground(Color.BLACK);
                }
            }
        }
    }
}
