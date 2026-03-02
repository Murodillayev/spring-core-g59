package uz.pdp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import uz.pdp.config.BeanConfig;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(BeanConfig.class);

        for (int i = 0; i < 100; i++) {
            MyService3 myService3 = context.getBean(MyService3.class);
            myService3.m3();
        }
    }
}

// heab (service1@asdsad)

// DI  -> ConI , FilI, SetI, InterI