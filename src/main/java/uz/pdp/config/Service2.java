package uz.pdp.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class Service2 {

    private Service1 service1;
    @Autowired
    public Service2(Service1 service1) {
        this.service1 = service1;
    }

    public Service2() {
        System.out.println("Service2() created");
    }

    public void m2() {
        System.out.println("m2 was called");
    }
}
