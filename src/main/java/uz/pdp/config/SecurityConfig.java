package uz.pdp.config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import uz.pdp.service.AuthUserService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private AuthUserService authUserService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(
                        auth -> {
                            auth
                                    .requestMatchers("/main", "/login", "/register")
                                    .permitAll()
                                    .requestMatchers("/author")
                                    .hasRole("ADMIN")
                                    .anyRequest()
                                    .authenticated(); // login bolgan bolishi shart degan config
                        }
                );

        http.userDetailsService(authUserService);

        http.formLogin(
                formLoginConfigurer -> {
                    formLoginConfigurer.loginPage("/login");
                    formLoginConfigurer.usernameParameter("usern");
                    formLoginConfigurer.passwordParameter("pass");
                    formLoginConfigurer.defaultSuccessUrl("/book", true);

                }
        );

        http.logout(
                logoutConfigurer -> {
                    logoutConfigurer.logoutUrl("/logout");
                    logoutConfigurer.logoutSuccessUrl("/login");
                }
        );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}


// no session -> stateless

// security + thymleaf

// user crud tugasin(majburiy)
// KUTUBXONACHI ROLDAGI USERLARGA foydalanuvchilar MENU KORINMASIN
// profile qismini qilish


// func1 (per:func1)
// func2 (per:func2)
// func3  (per:func3)
// func4  (per:func4)
// func5   (per:func5)

// funct1234
// funct123
// funct12

// Role entity  (MANAGER)
// Permission enum (P1,P2,P3,P4)

// user_per( user1, p1)
// user_per( user1, p2)
// user_per( user1, p3)
// user_per( user1, p4)
// user_per( user2, p1)
// user_per( user2, p2)
// user_per( user2, p3)
// user_per( user2, p4)


// user1 MANAGER
// user2 MANAGER
// user3 MANAGER
// user4 MANAGER


