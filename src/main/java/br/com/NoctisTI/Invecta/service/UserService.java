// UserService.java
package br.com.NoctisTI.Invecta.service;

import br.com.NoctisTI.Invecta.dto.UserDTO;
import br.com.NoctisTI.Invecta.entity.User;
import br.com.NoctisTI.Invecta.mapper.UserMapper;
import br.com.NoctisTI.Invecta.repository.SQL.UserSQLRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;
import br.com.NoctisTI.Invecta.exception.ResourceNotFoundException;
import br.com.NoctisTI.Invecta.exception.InvalidRequestException;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserSQLRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<UserDTO> findAll() {
        List<User> users = userRepository.findAll();
        return users.stream().map(userMapper::toDTO).toList();
    }

    public Optional<UserDTO> findById(Long id) {
        return userRepository.findById(id).map(userMapper::toDTO);
    }

    public UserDTO create(UserDTO dto) {
        User user = userMapper.toEntity(dto);
        user.setId(null);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(safeRole(dto.getRole()));
        return userMapper.toDTO(userRepository.save(user));
    }

    public UserDTO update(Long id, UserDTO dto) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        if (dto.getRole() != null) user.setRole(safeRole(dto.getRole()));
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }
        return userMapper.toDTO(userRepository.save(user));
    }

    private static String safeRole(String role) {
        if (role == null || role.isBlank()) return "USER";
        if ("USER".equals(role) || "ADMIN".equals(role)) return role;
        throw new InvalidRequestException("Supported roles: USER and ADMIN");
    }

    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}
