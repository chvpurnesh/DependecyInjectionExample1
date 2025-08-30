package com.SpringEx.SpringExample;

import org.springframework.boot.SpringApplication;
import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer {
    public void compile() {
        System.out.println("this code is compiled");
    }
}
