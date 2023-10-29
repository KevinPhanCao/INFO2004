package com.example.backend.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.web.ServerProperties;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.logout.LogoutSuccessHandler;
import org.springframework.security.web.authentication.session.SessionAuthenticationStrategy;
import org.springframework.security.web.session.InvalidSessionStrategy;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.example.backend.security.CertivideAuthenticationFilter;
import com.example.backend.security.CertivideAuthenticationProvider;
import com.example.backend.security.handler.CertivideAccessDeniedHandler;
import com.example.backend.security.handler.CertivideAuthenticationEntryPoint;
import com.example.backend.security.handler.CertivideAuthenticationFailureHandler;
import com.example.backend.security.handler.CertivideAuthenticationSuccessHandler;
import com.example.backend.security.handler.CertivideInvalidSessionStrategy;
import com.example.backend.security.handler.CertivideLogoutSuccessHandler;

@EnableWebSecurity
@Configuration
public class SecurityConfig {
    @Autowired
    private ServerProperties serverProperties;
    @Autowired
    private UserDetailsService userDetailsService;



    @SuppressWarnings("deprecation")
    @Bean
    public static PasswordEncoder passwordEncoder() {
        return NoOpPasswordEncoder.getInstance();
    }

    @Bean
    public AuthenticationProvider daoAuthenticationProvider() {
        CertivideAuthenticationProvider provider = new CertivideAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    @Bean
    public LogoutSuccessHandler logoutSuccessHandler() {
        return new CertivideLogoutSuccessHandler();
    }

    @Bean
    public AuthenticationEntryPoint authenticationEntryPoint() {
        return new CertivideAuthenticationEntryPoint();
    }

    @Bean
    public AccessDeniedHandler accessDeniedHandler() {
        return new CertivideAccessDeniedHandler();
    }

    @Bean
    public InvalidSessionStrategy invalidSessionStrategy() {
        return new CertivideInvalidSessionStrategy(
                serverProperties.getServlet().getSession().getCookie().getName());
    }

    @ConfigurationProperties(prefix = "cors.configuration")
    @Bean
    public CorsConfiguration corsConfiguration() {
        CorsConfiguration corsConfiguration = new CorsConfiguration();
        corsConfiguration.applyPermitDefaultValues();
        return corsConfiguration;
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        UrlBasedCorsConfigurationSource corsConfigurationSource = new UrlBasedCorsConfigurationSource();
        corsConfigurationSource.registerCorsConfiguration("/**", corsConfiguration());
        return corsConfigurationSource;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(AbstractHttpConfigurer::disable);
        http.cors(cors -> {
            cors.configurationSource(corsConfigurationSource());
        });
        http.authorizeHttpRequests(authorizeHttpRequests -> {
            authorizeHttpRequests.mvcMatchers("/v3/api-docs", "/v3/api-docs/**",
                    "/swagger-resources/**", "/swagger-ui.html", "/swagger-ui/**", "/webjars/**",
                    "/login/captcha", "/user/signup/**","/**").permitAll().anyRequest().authenticated();
        });
        http.logout(logout -> {
            logout.logoutUrl("/logout").logoutSuccessHandler(logoutSuccessHandler())
                    .invalidateHttpSession(true).deleteCookies(
                            serverProperties.getServlet().getSession().getCookie().getName());
        });
        http.exceptionHandling(exceptionHandling -> {
            exceptionHandling.accessDeniedHandler(accessDeniedHandler()).authenticationEntryPoint(
                    authenticationEntryPoint());
        });
        http.sessionManagement(sessionManagement -> {
            sessionManagement.invalidSessionStrategy(invalidSessionStrategy());
        });
        http.apply(new AuthenticationConfigurer());
        http.securityContext(securityContext -> {
            securityContext.requireExplicitSave(false);
        });
        return http.build();
    }

    static class AuthenticationConfigurer
            extends AbstractHttpConfigurer<AuthenticationConfigurer, HttpSecurity> {

        @Override
        public void configure(HttpSecurity http) throws Exception {
            CertivideAuthenticationFilter filter = new CertivideAuthenticationFilter();
            filter.setAuthenticationManager(http.getSharedObject(AuthenticationManager.class));
            filter.setAuthenticationSuccessHandler(new CertivideAuthenticationSuccessHandler());
            filter.setAuthenticationFailureHandler(new CertivideAuthenticationFailureHandler());
            filter.setSessionAuthenticationStrategy(
                    http.getSharedObject(SessionAuthenticationStrategy.class));
            http.addFilterBefore(filter, UsernamePasswordAuthenticationFilter.class);
        }
    }
}
