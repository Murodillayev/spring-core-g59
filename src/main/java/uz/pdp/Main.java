package uz.pdp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext("ioc-container.xml");

        for (int i = 0; i < 100; i++) {
            MyService1 myService1 = context.getBean(MyService1.class);
//            System.out.println(myService1);
            myService1.m1();
        }


    }
}

// heab (service1@asdsad)