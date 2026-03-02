package uz.pdp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import uz.pdp.config.BeanConfig;
import uz.pdp.config.SmsService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext context = new AnnotationConfigApplicationContext(BeanConfig.class);


        SmsService bean = context.getBean("smsService", SmsService.class);
        bean.send("Hello World");
    }
}

// heab (service1@asdsad)

// DI  -> ConI , FilI, SetI, InterI