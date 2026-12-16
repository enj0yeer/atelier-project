package ru.fa.atelier.config;

import ru.fa.atelier.security.CustomUserDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpMethod;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Настраивает аутентификацию, правила доступа по ролям и защиту веб-запросов.
 */
@Configuration
@EnableMethodSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final CustomUserDetailsService userDetailsService;

    /**
     * Создает кодировщик паролей на основе BCrypt.
     * @return настроенный кодировщик паролей
     */
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    /**
     * Создает провайдер аутентификации на основе учетных записей приложения.
     * @param passwordEncoder кодировщик сохраненных паролей
     * @return провайдер проверки учетных данных
     */
    @Bean
    public AuthenticationProvider authenticationProvider(PasswordEncoder passwordEncoder) {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(userDetailsService);
        provider.setPasswordEncoder(passwordEncoder);
        return provider;
    }

    /**
     * Получает менеджер аутентификации, настроенный Spring Security.
     * @param configuration конфигурация механизмов аутентификации
     * @return менеджер аутентификации
     * @throws Exception если Spring не может создать менеджер
     */
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration)
            throws Exception {
        return configuration.getAuthenticationManager();
    }

    /**
     * Настраивает доступ к маршрутам, вход, выход и обработку отказа в доступе.
     * @param http построитель цепочки фильтров безопасности
     * @param authenticationProvider провайдер проверки учетных данных
     * @return цепочка фильтров безопасности
     * @throws Exception если конфигурация цепочки завершилась ошибкой
     */
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            AuthenticationProvider authenticationProvider) throws Exception {
        http
            .authenticationProvider(authenticationProvider)
            .authorizeHttpRequests(authorize -> authorize
                .requestMatchers("/", "/about", "/login", "/register", "/css/**", "/js/**", "/images/**", "/error", "/error/**").permitAll()
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/statistics").hasAnyRole("ADMIN", "MASTER")
                .requestMatchers(HttpMethod.POST, "/orders/*/status").hasAnyRole("ADMIN", "MASTER")
                .requestMatchers("/orders/**").hasAnyRole("ADMIN", "MASTER", "CLIENT")
                .requestMatchers("/services/**").authenticated()
                .anyRequest().authenticated())
            .formLogin(form -> form
                .loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/services", true)
                .failureUrl("/login?error")
                .permitAll())
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll())
            .exceptionHandling(exceptions -> exceptions.accessDeniedPage("/error/403"));
        // CSRF-защита оставлена включённой; Thymeleaf добавляет токен в формы с th:action.
        return http.build();
    }
}
