package uz.pdp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MyService1Impl implements MyService1 {

    @Autowired
    private MyService2 myService2;

    @Override
    public void m1() {
        myService2.m2();
        System.out.println("m1 method works");
    }
}


