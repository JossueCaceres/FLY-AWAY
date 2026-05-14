package utec.flyaway.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import utec.flyaway.dto.NewIdDTO;
import utec.flyaway.dto.RegisterUserDTO;
import utec.flyaway.service.UserService;

import java.util.UUID;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<NewIdDTO> registrar(@Valid @RequestBody RegisterUserDTO dto) {
        var usuario = userService.register(dto);
        return ResponseEntity.status(201).body(new NewIdDTO(usuario.getId().toString()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<NewIdDTO> obtenerPorId(@PathVariable UUID id) {
        var usuario = userService.findById(id);
        return ResponseEntity.ok(new NewIdDTO(usuario.getId().toString()));
    }
}
