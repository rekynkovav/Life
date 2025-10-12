package ru.suveren;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import java.awt.*;

public class Main {
    public static void main(String[] args) {

        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
                Frame frame = context.getBean("frame", Frame.class);
                frame.created();
            }
        });
    }
}