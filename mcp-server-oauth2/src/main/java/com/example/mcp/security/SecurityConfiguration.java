package com.example.mcp.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

/**
 * The {@code SecurityConfiguration} class defines the security configuration
 * for the application using Spring Security.
 * <p>
 * This configuration enables web security and sets up authentication and
 * authorization rules for incoming HTTP requests.
 * </p>
 * 
 * @author
 * @version 1.0
 */
@Configuration
@EnableWebSecurity
class SecurityConfiguration {

	/**
	 * Configures the {@link SecurityFilterChain} for the application.
	 * <p>
	 * This method secures HTTP requests with authentication and OAuth2
	 * Authorization
	 * </p>
	 *
	 * @param http the {@link HttpSecurity} object used to configure web-based
	 *             security.
	 * @return a fully configured {@link SecurityFilterChain} instance.
	 * @throws Exception if an error occurs while building the security
	 *                   configuration.
	 */
	@Bean
	SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		return http
				.authorizeHttpRequests(
						auth -> auth.requestMatchers("/mcp/**").authenticated().anyRequest().authenticated())
				.oauth2AuthorizationServer(Customizer.withDefaults())
				.oauth2ResourceServer(resource -> resource.jwt(Customizer.withDefaults())).build();
	}
}
