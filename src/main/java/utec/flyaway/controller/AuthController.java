package utec.flyaway.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import utec.flyaway.dto.AuthTokenDTO;
import utec.flyaway.dto.LoginDTO;
import utec.flyaway.service.JwtService;
import utec.flyaway.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<AuthTokenDTO> login(@Valid @RequestBody LoginDTO dto) {
        var usuario = userService.findByEmail(dto.email());

        if (!passwordEncoder.matches(dto.password(), usuario.getPassword()))
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Contraseña incorrecta");

        return ResponseEntity.ok(new AuthTokenDTO(jwtService.generateToken(usuario.getId())));
    }
}
