package com.rentx.carrental.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import jakarta.annotation.PostConstruct;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		
		http .csrf(csrf->csrf.disable())
		.authorizeHttpRequests(auth->auth
//				.requestMatchers("/**").permitAll() 
			.requestMatchers(HttpMethod.POST,"/customer").permitAll()
			.requestMatchers(HttpMethod.GET,"/car").permitAll()
			.requestMatchers(HttpMethod.GET,"/car/*").permitAll()
//			.requestMatchers(HttpMethod.GET,"/car/**").permitAll()
			.requestMatchers("/rental/**").authenticated()
			.requestMatchers(HttpMethod.GET,"/customer/*").authenticated()
			.anyRequest().authenticated()
				);
		return http.build();
		
	}
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
//	@PostConstruct
//	public void init() {
//	    System.out.println("🎯 SECURITY CONFIG LOADED!..............................");
//	}
}
