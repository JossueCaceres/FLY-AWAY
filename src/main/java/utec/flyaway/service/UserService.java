package utec.flyaway.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import utec.flyaway.dto.RegisterUserDTO;
import utec.flyaway.entity.AppUser;
import utec.flyaway.repository.UserRepository;

import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public AppUser register(RegisterUserDTO dto) {
        if (userRepository.existsByEmail(dto.email()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El email ya está registrado");

        var usuario = new AppUser();
        usuario.setFirstName(dto.firstName());
        usuario.setLastName(dto.lastName());
        usuario.setEmail(dto.email());
        usuario.setPassword(passwordEncoder.encode(dto.password()));
        return userRepository.save(usuario);
    }

    public AppUser findByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email no registrado"));
    }

    public AppUser findById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    @Transactional
    public void deleteAll() {
        userRepository.deleteAll();
    }
}
