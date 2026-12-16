package ru.fa.atelier.security;

import ru.fa.atelier.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Находит учетную запись по электронной почте и предоставляет ее Spring Security.
 */
@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository userRepository;

    /** Загружает пользователя по нормализованному адресу электронной почты.
     * @param username введенное имя пользователя (email)
     * @return данные учетной записи для Spring Security
     * @throws UsernameNotFoundException если учетная запись с таким адресом не найдена
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username.trim().toLowerCase())
                .orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден"));
    }
}
