package com.in28minutes.spring.learn_spring_boot.game;

import org.springframework.stereotype.Component;

//@Component
public class SuperContraGame implements GamingConsole {

    public void up() {
        System.out.println("superContra up");
    }

    public void down() {
        System.out.println("superContra down");
    }

    public void left() {
        System.out.println("superContra left");
    }

    public void right() {
        System.out.println("superContra right");

    }
}