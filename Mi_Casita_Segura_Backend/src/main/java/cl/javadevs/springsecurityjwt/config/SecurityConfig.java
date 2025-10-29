package cl.javadevs.springsecurityjwt.config;

import cl.javadevs.springsecurityjwt.security.JwtAuthenticationEntryPoint;
import cl.javadevs.springsecurityjwt.security.JwtAuthenticationFilter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
//@CrossOrigin(origins = {"http://localhost:4200", "https://90mq3llg-4200.use.devtunnels.ms","https://micasitaseguraback-dqfufpbdg3fjasds.canadacentral-01.azurewebsites.net"}, maxAge = 3600)

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;
    private static final String ADMIN = "ADMIN";
    private static final String USER = "USER";

    @Autowired
    public SecurityConfig(JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint) {
        this.jwtAuthenticationEntryPoint = jwtAuthenticationEntryPoint;
    }

    @Bean
    AuthenticationManager authenticationManager(AuthenticationConfiguration authenticationConfiguration) throws Exception {
        return authenticationConfiguration.getAuthenticationManager();
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    JwtAuthenticationFilter jwtAuthenticationFilter() {
        return new JwtAuthenticationFilter();
    }

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf().disable()
                .cors()
                .and()
                .exceptionHandling()
                .authenticationEntryPoint(jwtAuthenticationEntryPoint)
                .and()
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                .and()
                .authorizeHttpRequests()
                .requestMatchers("/api/auth/**").permitAll()
                .requestMatchers("/ws/**").permitAll()
                .requestMatchers("/ws/**").permitAll()
                .requestMatchers("/api/catalogos/**").permitAll()
                .requestMatchers("/api/soportes/**").permitAll()
                .requestMatchers("/api/reservaciones/**").permitAll()
                .requestMatchers("/api/pagos/**").permitAll()
                .requestMatchers("/api/cobros/**").permitAll()
                .requestMatchers("/api/chat/**").permitAll()
                .requestMatchers("/api/correspondencia/**").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/celular/crear").hasAuthority(ADMIN)
                .requestMatchers(HttpMethod.GET,"/api/celular/listar").hasAnyAuthority(ADMIN, USER)
                .requestMatchers(HttpMethod.GET,"/api/rol/listar").hasAnyAuthority(ADMIN, USER)
                .requestMatchers(HttpMethod.GET,"/api/celular/listarId/**").hasAnyAuthority(ADMIN, USER)
                .requestMatchers(HttpMethod.DELETE,"/api/celular/eliminar/**").hasAuthority(ADMIN)
                .requestMatchers(HttpMethod.PUT, "/api/celular/actualizar").hasAuthority(ADMIN)
                /*.requestMatchers(HttpMethod.GET,"/api/chat/**").hasAnyAuthority(ADMIN, USER)*/
                .requestMatchers("/api/residencia/**").permitAll()
                .anyRequest().authenticated()
                .and()
                .httpBasic();

        http.addFilterBefore(jwtAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);
        return http.build();
    }

    /*@Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("http://localhost:4200","https://90mq3llg-4200.use.devtunnels.ms","https://aerolinealosprimos.azurewebsites.net")
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                        .allowedHeaders("*");
            }
        };
    }*/
}

