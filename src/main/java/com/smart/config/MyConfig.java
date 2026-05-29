package com.smart.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class MyConfig {

	// UserDetailsService Bean
	@Bean
	public UserDetailsService getUserDetailService() {
		return new UserDetailsServiceImpl();
	}

	// Password Encoder Bean
	@Bean
	public BCryptPasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	// Authentication Provider
	@Bean
	public DaoAuthenticationProvider authenticationProvider() {

		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(getUserDetailService());

		daoAuthenticationProvider.setPasswordEncoder(passwordEncoder());

		return daoAuthenticationProvider;
	}

	// Security Filter Chain
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http

				// Authorize Requests
				.authorizeHttpRequests(auth -> auth

						// Admin URLs
						.requestMatchers("/admin/**").hasRole("ADMIN")

						// User URLs
						.requestMatchers("/user/**").hasRole("USER")

						// Public URLs
						.requestMatchers("/**").permitAll())

				// Form Login
				.formLogin(form -> form
				    .loginPage("/signin")                  // Specifies your custom login endpoint
				    .loginProcessingUrl("/signin")        // Specifies the POST URL your HTML form submits to
				    .defaultSuccessUrl("/user/index", true) // Forces redirect to user dashboard after success
				    .permitAll()
				)
				// Disable CSRF
				.csrf(csrf -> csrf.disable());

		return http.build();
	}
}
