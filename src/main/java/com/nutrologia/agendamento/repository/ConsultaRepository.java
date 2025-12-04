package com.nutrologia.agendamento.repository;

import com.nutrologia.agendamento.entity.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Repository
public interface ConsultaRepository extends JpaRepository<Consulta, Long> {
    List<Consulta> findByData(LocalDate data);
    List<Consulta> findByNutrologoId(Long nutrologoId);
    List<Consulta> findByNutrologoIdAndData(Long nutrologoId, LocalDate data);
    boolean existsByDataAndHorario(LocalDate data, LocalTime horario);
}
