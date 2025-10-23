package ru.suveren;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;

import static ru.suveren.Frame.SIZE;

@Service
public class Life {
    int[][] tempArray;
    private byte lifeCount;

    @Autowired
    public void setFrame(Frame frame) {
        this.frame = frame;
    }

    @PostConstruct
    public void init(){
        tempArray = new int[SIZE][SIZE];
        lifeCount = 0;
    }

    Frame frame;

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

    void evolution() {

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                setLifeCount(i, j);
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