package ru.suveren;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Life life() {
        Life life = new Life();
        return life;
    }

    @Bean
    public Frame frame() {// айдишник этого бина это название метода
        Frame frame = new Frame();
        return frame;
    }
}
