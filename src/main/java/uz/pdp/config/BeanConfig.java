package uz.pdp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages = "uz.pdp")
public class BeanConfig {

    @Bean
    @Scope(value = "prototype")
    public Service3 service3() {
        return new Service3();
    }
}
// IOC -> beanlarni boshqarish, DI

// Bean - dastur tomonidan yaratilgan obekt
