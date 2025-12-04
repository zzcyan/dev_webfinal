package com.nutrologia.agendamento.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Data
@AllArgsConstructor
public class HorarioDisponivelDTO {
    private LocalDate data;
    private List<LocalTime> horarios;
}
