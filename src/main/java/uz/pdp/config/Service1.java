package uz.pdp.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Service1 {

    private Service2 service2;

    @Autowired
    public Service1(@Lazy Service2 service2) {
        this.service2 = service2;
    }

    public Service1() {
    }

    public void init() {
        System.out.println("init was called");
    }

    public void m1() {
        service2.m2();
        System.out.println("m1 was called");
    }

    public void destroy() {
        System.out.println("destroy was called");
    }

}


