package uz.pdp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
@ComponentScan(basePackages = "uz.pdp")
public class AppConfig {

}

// client -> tomcat -> dispatcherServlet ( / )  -> .. -> controller

// view resolver -> jsp, thymeleaf, velocity, freemaker, ...

