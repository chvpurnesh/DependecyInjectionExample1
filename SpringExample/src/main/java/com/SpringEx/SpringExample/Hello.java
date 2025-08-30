package com.SpringEx.SpringExample;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sound.midi.SysexMessage;

@Component
public class Hello
{

    int age;
    //@Autowired
  // @Qualifier("desktop")
    private Computer cmp;

   /* public Hello(Laptop laptop)
    {
        this.laptop = laptop;
    }

    @ Autowired
    public void  setLaptop(Laptop laptop)
    {
        this.laptop = laptop;
    }

    */
    public void wish()
    {
        System.out.println("this is the dependecies injuction");
        //cmp.compile();
    }
}
