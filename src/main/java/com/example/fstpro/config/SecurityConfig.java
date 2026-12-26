package com.example.fstpro.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import jakarta.servlet.DispatcherType;

@Configuration 
@EnableWebSecurity
public class SecurityConfig {

    @Autowired 
    private CustomAuthenticationSuccessHandler customHandler;


    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception{
        httpSecurity
            .authorizeHttpRequests(auth->auth
                .dispatcherTypeMatchers(DispatcherType.FORWARD, DispatcherType.ERROR).permitAll()
                .requestMatchers("/","/otp-verification","/otp-verify","/jakarta.faces.resource/**","/webjars/**","/Login_page.xhtml","/otp_page.xhtml","/favicon.ico").permitAll()
                .requestMatchers("/universal_dashboard.xhtml/**").hasAnyRole("RO","UH","HOHR","ADMIN")
                .requestMatchers("/admin_dashboard.xhtml").hasRole("ADMIN")
                .requestMatchers("/employee_details.xhtml/**").hasAnyRole("RO","UH","HOHR","ADMIN","EMP")
                .requestMatchers("/gap-analysis").hasRole("ADMIN")
                .anyRequest().authenticated()
        ).formLogin(form -> form
                .loginPage("/")
                .loginProcessingUrl("/login")
                .successHandler(customHandler)
                .failureUrl("/?error=true")
                .permitAll()
        
        ).logout(logout-> logout
            .logoutUrl("/logout")
            .logoutSuccessUrl("/")
            .invalidateHttpSession(true)
        );
        
            ;
        return httpSecurity.build();
        }

    @Bean 
    public PasswordEncoder passEncoder(){
        return NoOpPasswordEncoder.getInstance();
    }

    
}
