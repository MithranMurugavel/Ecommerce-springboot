package com.codingmart.ecommerce.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.core.userdetails.User;
@Configuration
public class SecurityConfig {
	@Bean
	SecurityFilterChain filterChain(HttpSecurity http) throws Exception {


	    return http
	        .csrf(csrf -> csrf.disable())

	        .authorizeHttpRequests(auth -> auth

	            .requestMatchers(
	                "/api/auth/login",
	                "/api/auth/register",
	                "/swagger-ui/**",
	                "/swagger-ui.html",
	                "/v3/api-docs/**"
	            ).permitAll()

	            .anyRequest().authenticated()
	        )

	        .httpBasic(Customizer.withDefaults())
	        .formLogin(form -> form.disable())
	        .build();
	}

	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
    public UserDetailsService userDetailService(PasswordEncoder pass) {

        UserDetails user = User.withUsername("user")
                .password(pass.encode("1234"))
                .roles("USER")
                .build();

        UserDetails admin = User.withUsername("againuser")
                .password(pass.encode("1234@"))
                .roles("ADMIN")
                .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

}
