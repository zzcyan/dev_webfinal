package com.nutrologia.agendamento.dto;

import com.nutrologia.agendamento.entity.Consulta;
import com.nutrologia.agendamento.entity.TipoConsulta;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class ConsultaResponseDTO {
    private Long id;
    private String nomePaciente;
    private String telefone;
    private String email;
    private TipoConsulta tipo;
    private LocalDate data;
    private LocalTime horario;

    public static ConsultaResponseDTO fromEntity(Consulta consulta) {
        ConsultaResponseDTO dto = new ConsultaResponseDTO();
        dto.setId(consulta.getId());
        dto.setNomePaciente(consulta.getNomePaciente());
        dto.setTelefone(consulta.getTelefone());
        dto.setEmail(consulta.getEmail());
        dto.setTipo(consulta.getTipo());
        dto.setData(consulta.getData());
        dto.setHorario(consulta.getHorario());
        return dto;
    }
}
