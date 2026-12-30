package com.akib.secondSpringBoot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {

    @Autowired
//    @Qualifier("laptop")
    private Computer c;

//    public Dev(Laptop lap){
//        this.lap = lap;
//    }

//    @Autowired
//    public void setLap(Laptop lap){
//        this.lap = lap;
//    }

    public void build(){

        c.compile();
        System.out.println("Building Something exiciting");
    }
}
