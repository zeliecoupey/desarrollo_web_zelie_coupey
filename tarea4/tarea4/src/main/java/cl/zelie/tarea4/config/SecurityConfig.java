package cl.zelie.tarea4.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    public static final String ROL_ADMIN = "ADMIN";
    public static final String ROL_AUDITOR = "AUDITOR";

    @Bean
    SecurityFilterChain filtros(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/admin-registros", "/admin-registros/**")
                    .hasRole(ROL_ADMIN)
                .requestMatchers("/mensajes-log", "/mensajes-log/**")
                    .hasAnyRole(ROL_ADMIN, ROL_AUDITOR)
                .anyRequest().permitAll()
            )
            .httpBasic(Customizer.withDefaults())
            // La API publica de la Tarea 4 (buscador / notas) no usa token CSRF
            .csrf(csrf -> csrf.ignoringRequestMatchers("/api/avistamientos/**"));

        return http.build();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    UserDetailsService usuarios(
            PasswordEncoder encoder,
            @Value("${app.security.admin-user}") String adminUser,
            @Value("${app.security.admin-password}") String adminPassword,
            @Value("${app.security.auditor-user}") String auditorUser,
            @Value("${app.security.auditor-password}") String auditorPassword) {

        return new InMemoryUserDetailsManager(
            User.withUsername(adminUser)
                .password(encoder.encode(adminPassword))
                .roles(ROL_ADMIN)
                .build(),
            User.withUsername(auditorUser)
                .password(encoder.encode(auditorPassword))
                .roles(ROL_AUDITOR)
                .build()
        );
    }
}