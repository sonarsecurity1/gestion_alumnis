package sn.esmt.gestionalumnis.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private static final String LOGIN = "/login";
    private static final String HOME = "/home";

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests((requests) -> requests
                .requestMatchers("/", "/css/**", "/js/**", "/images/**", "/webjars/**").permitAll() // Allow static resources
                .anyRequest().authenticated()
            )
            .formLogin((form) -> form
                .loginPage(LOGIN)
                .usernameParameter("matricule")
                .permitAll()
                .defaultSuccessUrl(HOME, true)
            )
            .oauth2Login((oauth2) -> oauth2
                .loginPage(LOGIN)
                .defaultSuccessUrl(HOME, true)
            )
            .logout((logout) -> logout
                .logoutSuccessUrl(LOGIN)
                .permitAll()
            );

        return http.build();
    }
}
