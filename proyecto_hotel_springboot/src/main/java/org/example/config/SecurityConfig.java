package org.example.config;

import org.example.security.JwtAuthenticationFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import java.util.List;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {
    private final JwtAuthenticationFilter filter;
    public SecurityConfig(JwtAuthenticationFilter filter) { this.filter = filter; }
    @Bean PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }
    @Bean AuthenticationManager authenticationManager(AuthenticationConfiguration c) throws Exception { return c.getAuthenticationManager(); }

    @Bean SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.cors(cors -> {}).csrf(csrf -> csrf.disable())
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(a -> a
                .requestMatchers("/auth/**", "/api/auth/**", "/ws/**", "/swagger-ui/**", "/v3/api-docs/**", "/h2-console/**").permitAll()
                .requestMatchers(HttpMethod.GET, "/habitaciones/**", "/api/habitaciones/**", "/tipos-habitacion/**", "/api/tipos-habitacion/**").authenticated()
                .requestMatchers(HttpMethod.POST, "/reservas/**", "/api/reservas/**").hasAnyRole("USER", "CLIENTE", "ADMIN", "RECEPCIONISTA")
                .requestMatchers(HttpMethod.GET, "/reservas/mis-reservas", "/api/reservas/mis-reservas").hasAnyRole("USER", "CLIENTE")
                .requestMatchers(HttpMethod.PATCH, "/reservas/*/cancelar", "/api/reservas/*/cancelar").hasAnyRole("USER", "CLIENTE", "ADMIN", "RECEPCIONISTA")
                .requestMatchers("/reservas/**", "/api/reservas/**").hasAnyRole("ADMIN", "RECEPCIONISTA")
                .requestMatchers("/limpieza/**", "/api/limpieza/**").hasAnyRole("ADMIN", "LIMPIEZA")
                .requestMatchers("/seguridad/**", "/api/seguridad/**").hasAnyRole("ADMIN", "SEGURIDAD")
                .requestMatchers(HttpMethod.GET, "/restaurante/menus/**", "/api/restaurante/menus/**").authenticated()
                .requestMatchers(HttpMethod.POST, "/restaurante/reservas-mesa", "/api/restaurante/reservas-mesa", "/restaurante/pedidos-habitacion", "/api/restaurante/pedidos-habitacion").hasAnyRole("USER", "CLIENTE")
                .requestMatchers(HttpMethod.GET, "/restaurante/mis-reservas-mesa", "/api/restaurante/mis-reservas-mesa", "/restaurante/mis-pedidos-habitacion", "/api/restaurante/mis-pedidos-habitacion").hasAnyRole("USER", "CLIENTE")
                .requestMatchers("/restaurante/**", "/api/restaurante/**").hasAnyRole("ADMIN", "RESTAURANTE", "RECEPCIONISTA")
                .requestMatchers("/reportes/**", "/api/reportes/**").hasAnyRole("ADMIN", "RECEPCIONISTA")
                .requestMatchers(HttpMethod.PATCH, "/habitaciones/*/agendar", "/api/habitaciones/*/agendar").hasAnyRole("USER", "CLIENTE", "ADMIN", "RECEPCIONISTA")
                .requestMatchers(HttpMethod.PATCH, "/habitaciones/*/recepcion", "/api/habitaciones/*/recepcion", "/habitaciones/*/disponibilidad", "/api/habitaciones/*/disponibilidad", "/habitaciones/*/estado", "/api/habitaciones/*/estado").hasAnyRole("ADMIN", "RECEPCIONISTA")
                .requestMatchers("/usuarios/**", "/api/usuarios/**", "/tipos-habitacion/**", "/api/tipos-habitacion/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.POST, "/habitaciones/**", "/api/habitaciones/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.PUT, "/habitaciones/**", "/api/habitaciones/**").hasRole("ADMIN")
                .requestMatchers(HttpMethod.DELETE, "/habitaciones/**", "/api/habitaciones/**").hasRole("ADMIN")
                .anyRequest().authenticated())
            .headers(h -> h.frameOptions(f -> f.disable()))
            .addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class).build();
    }
    @Bean CorsConfigurationSource corsConfigurationSource() { CorsConfiguration config = new CorsConfiguration(); config.setAllowedOrigins(List.of("http://localhost:4200")); config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "PATCH", "OPTIONS")); config.setAllowedHeaders(List.of("*")); config.setAllowCredentials(true); UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource(); source.registerCorsConfiguration("/**", config); return source; }
}
