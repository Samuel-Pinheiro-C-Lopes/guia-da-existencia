package io.github.samuelpinheiroclopes.guia_da_existencia.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // 1. Desativa CSRF apenas para poder testar via POST/PUT sem tokens complexos
            .csrf(csrf -> csrf.disable())
            
            // 2. Define regras de autorização
            .authorizeHttpRequests(auth -> auth
                // Libera Swagger e Documentação
                .requestMatchers("/swagger-ui/**", "/v3/api-docs/**", "/swagger-ui.html").permitAll()
                // Libera suas APIs (ajuste o padrão conforme seu Controller)
                .requestMatchers("/api/**", "/v1/**").permitAll() 
                // Qualquer outra coisa exige login
                .anyRequest().authenticated()
            )
            // 3. Mantém autenticação básica (caso precise usar /login ou básico)
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}