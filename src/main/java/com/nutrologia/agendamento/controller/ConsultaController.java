package com.nutrologia.agendamento.controller;

import com.nutrologia.agendamento.dto.AgendarConsultaDTO;
import com.nutrologia.agendamento.dto.ConsultaResponseDTO;
import com.nutrologia.agendamento.dto.HorarioDisponivelDTO;
import com.nutrologia.agendamento.service.ConsultaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ConsultaController {

    private final ConsultaService consultaService;

    @GetMapping("/horarios-disponiveis")
    public ResponseEntity<HorarioDisponivelDTO> buscarHorariosDisponiveis(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        HorarioDisponivelDTO horarios = consultaService.buscarHorariosDisponiveis(data);
        return ResponseEntity.ok(horarios);
    }

    @PostMapping("/consultas")
    public ResponseEntity<?> agendar(@Valid @RequestBody AgendarConsultaDTO dto) {
        try {
            ConsultaResponseDTO consulta = consultaService.agendar(dto);
            return ResponseEntity.ok(consulta);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }

    @DeleteMapping("/consultas/{id}")
    public ResponseEntity<?> cancelar(@PathVariable Long id, Authentication authentication) {
        try {
            String email = authentication.getName();
            consultaService.cancelar(id, email);
            return ResponseEntity.ok(Map.of("mensagem", "Consulta cancelada com sucesso"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(Map.of("erro", e.getMessage()));
        }
    }
}
