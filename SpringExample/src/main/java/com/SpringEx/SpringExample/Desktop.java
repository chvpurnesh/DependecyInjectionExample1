package com.SpringEx.SpringExample;

import org.springframework.stereotype.Component;

@Component
public class Desktop implements Computer {
    public void compile()
    {
        System.out.println("this code is compiled");
    }
}
