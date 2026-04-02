package in.bushansirgur.moneymanager.config;

import in.bushansirgur.moneymanager.security.JwtRequestFilter;
import in.bushansirgur.moneymanager.service.AppUserDetailsService;
import in.bushansirgur.moneymanager.util.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

/**
 * Test security configuration.
 *
 * Key fix: JwtRequestFilter is a OncePerRequestFilter — even when mocked,
 * its doFilterInternal is never called by default, so the filter chain STOPS
 * and no controller is ever reached (Handler: Type = null, Body = empty).
 *
 * We configure the mock to call doFilter so the chain continues normally.
 */
@TestConfiguration
public class TestSecurityConfig {

    @MockitoBean
    AppUserDetailsService appUserDetailsService;

    @MockitoBean
    JwtUtil jwtUtil;

    @Bean
    JwtRequestFilter jwtRequestFilter() throws Exception {
        JwtRequestFilter mock = Mockito.mock(JwtRequestFilter.class);
        // Let the filter chain continue — without this every request stops here
        Mockito.doAnswer(inv -> {
            HttpServletRequest req  = inv.getArgument(0);
            HttpServletResponse res = inv.getArgument(1);
            FilterChain chain       = inv.getArgument(2);
            chain.doFilter(req, res);
            return null;
        }).when(mock).doFilter(
            Mockito.any(HttpServletRequest.class),
            Mockito.any(HttpServletResponse.class),
            Mockito.any(FilterChain.class)
        );
        return mock;
    }

    @Bean
    public SecurityFilterChain testSecurityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable)
            .sessionManagement(s -> s.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/status", "/health", "/register", "/activate", "/login").permitAll()
                .anyRequest().authenticated()
            )
            .exceptionHandling(ex -> ex
                .authenticationEntryPoint((req, res, e) -> res.sendError(401, "Unauthorized"))
            );
        return http.build();
    }
}
