package com.meuprojeto.sistemadeusuarios.controller;

import com.meuprojeto.sistemadeusuarios.dto.UsuarioRequestDTO;
import com.meuprojeto.sistemadeusuarios.dto.UsuarioResponseDTO;
import com.meuprojeto.sistemadeusuarios.model.Usuarios;
import com.meuprojeto.sistemadeusuarios.repository.UsuarioRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {
    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> cadastrar(@RequestBody @Valid UsuarioRequestDTO request) {
        Usuarios usuario = new Usuarios();
        usuario.setNome(request.getNome());
        usuario.setEmail(request.getEmail());
        String senhaCriptografada = passwordEncoder.encode(request.getSenha());
        usuario.setSenha(senhaCriptografada);
        Usuarios usuarioSalvo = repository.save(usuario);
        UsuarioResponseDTO response = new UsuarioResponseDTO();
        response.setId(usuarioSalvo.getId());
        response.setNome(usuarioSalvo.getNome());
        response.setEmail(usuarioSalvo.getEmail());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<Usuarios>> listar() {
        List<Usuarios> listaUsuarios = repository.findAll();

        return ResponseEntity.ok(listaUsuarios);
    }
}