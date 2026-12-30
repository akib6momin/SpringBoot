package com.akib.secondSpringBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev {

    @Autowired
    private Laptop lap;

//    public Dev(Laptop lap){
//        this.lap = lap;
//    }

//    @Autowired
//    public void setLap(Laptop lap){
//        this.lap = lap;
//    }

    public void build(){

        lap.compile();
        System.out.println("Building Something exiciting");
    }
}
