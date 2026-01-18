package com.example1.project.config;


import com.example1.project.util.LoggerUtil;
import com.example1.project.util.Constant;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import javax.crypto.SecretKey;
import java.util.List;

@Slf4j
@Configuration
@RequiredArgsConstructor
public class SecurityConfig {
	private static final String[] SWAGGER_WHITELIST = {
			"/swagger-ui.html",
			"/swagger-ui/**",
			"/v3/api-docs/**",
			"/swagger-resources/**",
			"swagger-resources"
	};
	/**
	 * Logger Util
	 */
	private final LoggerUtil loggerUtil;

	@Value("${cors.allowed-origins}")
	private String allowedOrigins;

	/**
	 * Security filter chain
	 * @param http HTTP Security
	 * @return SecurityFilterChain object
	 * @throws Exception If not able to configure security filter chain
	 */
	@Bean
	SecurityFilterChain securityFilterChain (HttpSecurity http) throws Exception {
		return http
				.csrf(AbstractHttpConfigurer::disable)
				.cors(cors -> cors.configurationSource(corsConfigurationSource()))
				.authorizeHttpRequests(authorizationManagerRequestMatcherRegistry -> authorizationManagerRequestMatcherRegistry
						.requestMatchers("/api/v1/citizen-api/public**").permitAll()
						.requestMatchers("/", "/health").permitAll()
						.requestMatchers(SWAGGER_WHITELIST).permitAll()
						.anyRequest().authenticated())
				.oauth2ResourceServer(oauth2 -> oauth2.jwt(jwtConfigurer -> jwtConfigurer.decoder(jwtDecoder())))
				.build();
	}
	@Value("${token.signing.key}")
	private String jwtSigningKey;
	private SecretKey generateSecretKey() {
		byte[] keyBytes = Decoders.BASE64.decode(jwtSigningKey);
		return Keys.hmacShaKeyFor(keyBytes);
	}
	@Bean
	public JwtDecoder jwtDecoder() {
		String logLocation = loggerUtil.getLogLocation(getClass().getName(), Thread.currentThread().getStackTrace());
		log.debug(Constant.LOGGER_PLACE_HOLDER_1, logLocation);
		return NimbusJwtDecoder.withSecretKey(generateSecretKey()).build();
	}


	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}
	/**
	 * CORS configuration bean to allow external websites to access this application
	 * @return CORS Configuration source
	 */
	@Bean
	CorsConfigurationSource corsConfigurationSource() {
		CorsConfiguration configuration = new CorsConfiguration();
		/*configuration.setAllowedOrigins(List.of("http://localhost:4200","http://localhost:9005","http://local.medicodb.com:9005",
				"http://devartem.s3-website.ap-south-1.amazonaws.com","http://65.0.125.113:9005","http://dev.medicodb.com:9005",
				"http://qaartem.s3-website.ap-south-1.amazonaws.com","http://15.207.18.183:9005","http://qa.medicodb.com:9005",
				"http://sandbox.smarthealth.care","http://smarthealth.care",
				"https://qa.bmchealth.in"));*/
		configuration.setAllowedOrigins(List.of(allowedOrigins.split(",")));
		configuration.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE"));
		configuration.setAllowedHeaders(List.of("Authorization", "Content-Type"));
		UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
		source.registerCorsConfiguration("/**",configuration);
		return source;
	}
}