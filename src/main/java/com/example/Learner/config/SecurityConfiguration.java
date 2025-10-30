package com.example.Learner.config;

import com.example.Learner.services.CustomerUserDetailsService;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.RequestMatcher;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {
    @Bean
    public SecurityFilterChain securityFilter(HttpSecurity http) throws Exception{
        http.authenticationProvider(DaoAuthentication());
        http.csrf(csrf-> csrf.disable());
        http.authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login", "/signup/**", "/css/**", "/js/**", "/Images/**").permitAll()
                        .requestMatchers("/home/edit-courses","/home/add-courses").hasRole("Admin")
                        .requestMatchers("/home/**").authenticated()
                        .anyRequest().permitAll()
                ).formLogin(form->form.defaultSuccessUrl("/home").loginPage("/login"));
        return http.build();
    }
    @Bean
    public UserDetailsService userDetailsService(){
        return new CustomerUserDetailsService();
    }
    @Bean
    public DaoAuthenticationProvider DaoAuthentication(){
        DaoAuthenticationProvider Dao = new DaoAuthenticationProvider();
        Dao.setUserDetailsService(userDetailsService());
        Dao.setPasswordEncoder(passwordEncoder());
        return Dao;
    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

}
