package uz.pdp.config;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import java.util.Collections;
import java.util.List;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(
                        auth -> {
                            auth
                                    .requestMatchers("/login")
                                    .permitAll()
                                    .anyRequest()
                                    .authenticated(); // login bolgan bolishi shart degan config
                        }
                );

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
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        UserDetails user = new User("admin", passwordEncoder.encode("123"), Collections.emptyList());
        UserDetails user2 = new User("user1", passwordEncoder.encode("123"), Collections.emptyList());
        UserDetails user3 = new User("user2", passwordEncoder.encode("123"), Collections.emptyList());
        UserDetails user4 = new User("user3", passwordEncoder.encode("123"), Collections.emptyList());
        return new InMemoryUserDetailsManager(user, user2, user3, user4);
    }
//    @Bean
//    public UserDetailsService userDetailsService() {
//
//        UserDetails user = new User("admin", "123", Collections.emptyList());
//        UserDetails user2 = new User("user1", "123", Collections.emptyList());
//        UserDetails user3 = new User("user2", "123", Collections.emptyList());
//        UserDetails user4 = new User("user3","123", Collections.emptyList());
//        return new InMemoryUserDetailsManager(user, user2, user3, user4);
//    }

//    @Bean
//    public PasswordEncoder passwordEncoder() {
//        return NoOpPasswordEncoder.getInstance();
//    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    // admin 123    -> {user, jasjkhsajdkhhj21hjk31}
}
