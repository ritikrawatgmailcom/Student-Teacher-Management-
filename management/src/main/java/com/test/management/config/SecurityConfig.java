package com.test.management.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                // Admin has full access
                .requestMatchers(new AntPathRequestMatcher("/dashboard/**")).hasRole("ADMIN")
                .requestMatchers(new AntPathRequestMatcher("/teachers/**")).hasRole("ADMIN")
                .requestMatchers(new AntPathRequestMatcher("/students/**")).hasAnyRole("ADMIN", "TEACHER")

                // Allow login page
                .requestMatchers(new AntPathRequestMatcher("/login")).permitAll()

                // Any other request must be authenticated
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                // ✅ No custom login page, use Spring Security’s default
                .successHandler((request, response, authentication) -> {
                    String role = authentication.getAuthorities().iterator().next().getAuthority();
                    if (role.equals("ROLE_ADMIN")) {
                        response.sendRedirect("/dashboard"); // Admin → Dashboard
                    } else if (role.equals("ROLE_TEACHER")) {
                        response.sendRedirect("/students"); // Teacher → Student page
                    } else {
                        response.sendRedirect("/login?error"); // fallback
                    }
                })
                .permitAll()
                
                
                
                
            )
            .logout(logout -> logout.permitAll());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
