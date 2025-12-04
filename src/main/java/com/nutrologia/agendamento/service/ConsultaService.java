package com.nutrologia.agendamento.service;

import com.nutrologia.agendamento.dto.AgendarConsultaDTO;
import com.nutrologia.agendamento.dto.ConsultaResponseDTO;
import com.nutrologia.agendamento.dto.HorarioDisponivelDTO;
import com.nutrologia.agendamento.entity.Consulta;
import com.nutrologia.agendamento.entity.Nutrologo;
import com.nutrologia.agendamento.repository.ConsultaRepository;
import com.nutrologia.agendamento.repository.NutrologoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final NutrologoRepository nutrologoRepository;

    @Value("${consulta.horario.inicio}")
    private int horarioInicio;

    @Value("${consulta.horario.fim}")
    private int horarioFim;

    public HorarioDisponivelDTO buscarHorariosDisponiveis(LocalDate data) {
        // Verifica se é dia útil (segunda a sexta)
        DayOfWeek diaSemana = data.getDayOfWeek();
        if (diaSemana == DayOfWeek.SATURDAY || diaSemana == DayOfWeek.SUNDAY) {
            return new HorarioDisponivelDTO(data, new ArrayList<>());
        }

        // Busca consultas já agendadas
        List<Consulta> consultasAgendadas = consultaRepository.findByData(data);
        List<LocalTime> horariosOcupados = consultasAgendadas.stream()
                .map(Consulta::getHorario)
                .collect(Collectors.toList());

        // Gera todos os horários possíveis e filtra os disponíveis
        List<LocalTime> horariosDisponiveis = new ArrayList<>();
        for (int hora = horarioInicio; hora < horarioFim; hora++) {
            LocalTime horario = LocalTime.of(hora, 0);
            if (!horariosOcupados.contains(horario)) {
                horariosDisponiveis.add(horario);
            }
        }

        return new HorarioDisponivelDTO(data, horariosDisponiveis);
    }

    public ConsultaResponseDTO agendar(AgendarConsultaDTO dto) {
        // Validações
        DayOfWeek diaSemana = dto.getData().getDayOfWeek();
        if (diaSemana == DayOfWeek.SATURDAY || diaSemana == DayOfWeek.SUNDAY) {
            throw new RuntimeException("Não há atendimento aos finais de semana");
        }

        int hora = dto.getHorario().getHour();
        if (hora < horarioInicio || hora >= horarioFim) {
            throw new RuntimeException("Horário fora do período de atendimento (8h às 18h)");
        }

        if (dto.getHorario().getMinute() != 0) {
            throw new RuntimeException("Consultas devem ser agendadas em horas cheias");
        }

        if (consultaRepository.existsByDataAndHorario(dto.getData(), dto.getHorario())) {
            throw new RuntimeException("Horário já está ocupado");
        }

        // Busca o primeiro nutrólogo cadastrado (Dra. Fernanda)
        Nutrologo nutrologo = nutrologoRepository.findAll().stream()
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Nenhum nutrólogo cadastrado no sistema"));

        Consulta consulta = new Consulta();
        consulta.setNomePaciente(dto.getNomePaciente());
        consulta.setTelefone(dto.getTelefone());
        consulta.setEmail(dto.getEmail());
        consulta.setTipo(dto.getTipo());
        consulta.setData(dto.getData());
        consulta.setHorario(dto.getHorario());
        consulta.setNutrologo(nutrologo);

        Consulta consultaSalva = consultaRepository.save(consulta);
        return ConsultaResponseDTO.fromEntity(consultaSalva);
    }

    public List<ConsultaResponseDTO> buscarAgenda(String emailNutrologo) {
        Nutrologo nutrologo = nutrologoRepository.findByEmail(emailNutrologo)
                .orElseThrow(() -> new RuntimeException("Nutrólogo não encontrado"));

        return consultaRepository.findByNutrologoId(nutrologo.getId()).stream()
                .map(ConsultaResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<ConsultaResponseDTO> buscarAgendaPorData(String emailNutrologo, LocalDate data) {
        Nutrologo nutrologo = nutrologoRepository.findByEmail(emailNutrologo)
                .orElseThrow(() -> new RuntimeException("Nutrólogo não encontrado"));

        return consultaRepository.findByNutrologoIdAndData(nutrologo.getId(), data).stream()
                .map(ConsultaResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public void cancelar(Long id, String emailNutrologo) {
        Consulta consulta = consultaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consulta não encontrada"));

        if (!consulta.getNutrologo().getEmail().equals(emailNutrologo)) {
            throw new RuntimeException("Você não tem permissão para cancelar esta consulta");
        }

        consultaRepository.delete(consulta);
    }
}
