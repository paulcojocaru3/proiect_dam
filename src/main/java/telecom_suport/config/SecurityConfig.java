package telecom_suport.config;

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

// Sprint 4 - Spring Security
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session -> session
                        .sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS))

                .authorizeHttpRequests(auth -> auth

                        // Gestionarea utilizatorilor
                        .requestMatchers(
                                "/api/utilizatori/**",
                                "/rest/utilizatori/**")
                        .hasRole("ADMINISTRATOR")

                        // Consultarea resurselor
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/**",
                                "/rest/**")
                        .authenticated()

                        // Operatiuni de workflow
                        .requestMatchers("/api/workflow/**")
                        .hasAnyRole(
                                "ADMINISTRATOR",
                                "COORDONATOR",
                                "OPERATOR",
                                "ANGAJAT_RESPONSABIL")

                        // Modificarea celorlalte resurse
                        .requestMatchers("/api/**", "/rest/**")
                        .hasAnyRole(
                                "ADMINISTRATOR",
                                "COORDONATOR")

                        .anyRequest().denyAll()
                )

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}