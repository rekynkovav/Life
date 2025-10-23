package ru.suveren;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import ru.suveren.configuration.AppConfig;

import java.awt.*;

@SpringBootApplication
public class Main {
    private Frame frame;

    @Autowired
    public void setFrame(Frame frame) {
        this.frame = frame;
    }

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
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