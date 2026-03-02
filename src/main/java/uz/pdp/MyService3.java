package uz.pdp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.print.attribute.standard.OrientationRequested;

@Component
public class MyService3 {


    private  MyService2 myService2;

    @Autowired
    public MyService3(MyService2 myService2) {
        this.myService2 = myService2;
    }

    public void m3() {
        myService2.m2();
        System.out.println("m3 method works");
    }
}
