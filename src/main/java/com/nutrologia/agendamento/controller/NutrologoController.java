package com.nutrologia.agendamento.controller;

import com.nutrologia.agendamento.dto.*;
import com.nutrologia.agendamento.entity.Nutrologo;
import com.nutrologia.agendamento.service.ConsultaService;
import com.nutrologia.agendamento.service.NutrologoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/nutrologo")
@RequiredArgsConstructor
public class NutrologoController {

    private final NutrologoService nutrologoService;
    private final ConsultaService consultaService;

    @PostMapping("/cadastro")
    public ResponseEntity<?> cadastrar(@Valid @RequestBody CadastroNutrologoDTO dto) {
        try {
            Nutrologo nutrologo = nutrologoService.cadastrar(dto);
            return ResponseEntity.ok(Map.of(
                    "mensagem", "Nutrólogo cadastrado com sucesso",
                    "id", nutrologo.getId(),
                    "nome", nutrologo.getNome(),
                    "email", nutrologo.getEmail()
            ));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginDTO dto) {
        try {
            TokenDTO token = nutrologoService.login(dto);
            return ResponseEntity.ok(token);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @GetMapping("/agenda")
    public ResponseEntity<List<ConsultaResponseDTO>> buscarAgenda(Authentication authentication) {
        String email = authentication.getName();
        List<ConsultaResponseDTO> consultas = consultaService.buscarAgenda(email);
        return ResponseEntity.ok(consultas);
    }

    @GetMapping("/agenda/{data}")
    public ResponseEntity<List<ConsultaResponseDTO>> buscarAgendaPorData(
            Authentication authentication,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        String email = authentication.getName();
        List<ConsultaResponseDTO> consultas = consultaService.buscarAgendaPorData(email, data);
        return ResponseEntity.ok(consultas);
    }
}
