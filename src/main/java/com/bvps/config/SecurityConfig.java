package com.bvps.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.bvps.security.JwtAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

	@Autowired
	private JwtAuthenticationFilter jwtFilter;

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

		http.csrf(csrf -> csrf.disable())

				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

				.authorizeHttpRequests(auth -> auth

						.requestMatchers(HttpMethod.POST, "qlqt/auth/login").permitAll()
						.requestMatchers(HttpMethod.GET, "/api/khoa-phong").permitAll()
						
						// ADMIN
						.requestMatchers("/api/quy-trinh").hasRole("ADMIN")
						.requestMatchers("/api/cau-hoi").hasRole("ADMIN")
						.requestMatchers("/api/dap-an").hasRole("ADMIN")
						.requestMatchers("/api/bai-kiem-tra").hasRole("ADMIN")
						.requestMatchers("/api/ket-qua").hasRole("ADMIN")
						.requestMatchers("/api/nguoi-dung").hasRole("ADMIN")
						.requestMatchers("/api/khoa-phong").hasRole("ADMIN")
						
						
						
						// ADMIN
						.requestMatchers("/admin").hasRole("ADMIN")

						// còn lại phải đăng nhập
						.anyRequest().authenticated()

				).addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}
}
