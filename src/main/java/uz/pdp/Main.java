package uz.pdp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import uz.pdp.config.BeanConfig;
import uz.pdp.config.Service1;
import uz.pdp.config.Service2;
import uz.pdp.config.Service3;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext iocContainer = new AnnotationConfigApplicationContext(BeanConfig.class);
//        ApplicationContext iocContainer = new ClassPathXmlApplicationContext("ico.xml");

//        Service2 service2 = iocContainer.getBean(Service2.class);
//        Service1 service1 = iocContainer.getBean(Service1.class);
//        Service2 service2_1 = iocContainer.getBean(Service2.class);
//        Service2 service2_2 = iocContainer.getBean(Service2.class);
//        Service2 service2_3 = iocContainer.getBean(Service2.class);
        Service1 service1 = iocContainer.getBean(Service1.class);
        service1.m1();
//        System.out.println(service2);
//        System.out.println(service2_1);
//        System.out.println(service2_2);
//        System.out.println(service2_3);


//        service3.m3();

//        System.out.println(service3);
//        System.out.println(iocContainer.getBean(Service3.class));
//        System.out.println(iocContainer.getBean(Service3.class));
//        System.out.println(iocContainer.getBean(Service3.class));
//        System.out.println(iocContainer.getBean(Service3.class));


    }
}

// heab (service1@asdsad)

// DI  -> ConI , FilI, SetI, InterI

// Bean scope -> singleton, protype, request, session, application, websocket
// Bean fetch type -> lazy, eager(not lazy)