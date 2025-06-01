package br.com.NoctisTI.Invecta.security;

import br.com.NoctisTI.Invecta.entity.User;
import br.com.NoctisTI.Invecta.repository.SQL.UserSQLRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserSQLRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado com email: " + email));

        return org.springframework.security.core.userdetails.User.builder()
            .username(user.getEmail()) // email aqui
            .password(user.getPassword())
            .roles(user.getRole() != null ? user.getRole() : "USER")
            .build();
    }
}
