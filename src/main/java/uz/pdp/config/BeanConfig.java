package uz.pdp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "uz.pdp")
public class BeanConfig {

    @Bean("devSmsService")
    public SmsService devSmsService() {
        return new DevSmsServiceImpl();
    }

    @Bean("smsService")
    public SmsService smsService() {
        return new SmsServiceImpl();
    }

}
// IOC -> beanlarni boshqarish, DI

// Bean - dastur tomonidan yaratilgan obekt
