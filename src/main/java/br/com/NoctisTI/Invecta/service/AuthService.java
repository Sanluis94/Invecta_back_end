package br.com.NoctisTI.Invecta.service;

import br.com.NoctisTI.Invecta.dto.AuthRequest;
import br.com.NoctisTI.Invecta.dto.AuthResponse;
import br.com.NoctisTI.Invecta.dto.RegisterRequest;
import br.com.NoctisTI.Invecta.entity.User;
import br.com.NoctisTI.Invecta.repository.SQL.UserSQLRepository;
import br.com.NoctisTI.Invecta.security.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserSQLRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());

        userRepository.save(user);

        String token = jwtUtil.generateToken(user.getUsername());
        return new AuthResponse(token);
    }

    public AuthResponse login(AuthRequest request) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getEmail(), request.getPassword() // agora usando email
            )
        );
        String token = jwtUtil.generateToken(request.getEmail());
        return new AuthResponse(token);
    }

}
