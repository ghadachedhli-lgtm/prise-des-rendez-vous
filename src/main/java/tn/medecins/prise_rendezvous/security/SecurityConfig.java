package tn.medecins.prise_rendezvous.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(
                        SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(HttpMethod.GET, "/api/specialites/**",
                                "/api/medecins",
                                "/api/medecins/{id}").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/specialites",
                                "/api/medecins").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT,
                                "/api/specialites/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE,
                                "/api/specialites/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.POST,
                                "/api/rendezvous").hasRole("PATIENT")
                        .anyRequest().denyAll())
                .httpBasic(Customizer.withDefaults());
        return http.build();}
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
