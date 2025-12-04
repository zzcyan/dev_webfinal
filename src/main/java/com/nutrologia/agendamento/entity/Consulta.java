package com.nutrologia.agendamento.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
public class Consulta {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "O nome do paciente é obrigatório")
    @Column(nullable = false)
    private String nomePaciente;

    @NotBlank(message = "O telefone é obrigatório")
    @Column(nullable = false)
    private String telefone;

    @NotBlank(message = "O e-mail é obrigatório")
    @Email(message = "E-mail inválido")
    @Column(nullable = false)
    private String email;

    @NotNull(message = "O tipo de consulta é obrigatório")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TipoConsulta tipo;

    @NotNull(message = "A data é obrigatória")
    @Column(nullable = false)
    private LocalDate data;

    @NotNull(message = "O horário é obrigatório")
    @Column(nullable = false)
    private LocalTime horario;

    @NotNull(message = "O nutrólogo é obrigatório")
    @ManyToOne
    @JoinColumn(name = "nutrologo_id", nullable = false)
    private Nutrologo nutrologo;

    public Consulta() {
    }

    public Consulta(Long id, String nomePaciente, String telefone, String email, TipoConsulta tipo, LocalDate data, LocalTime horario, Nutrologo nutrologo) {
        this.id = id;
        this.nomePaciente = nomePaciente;
        this.telefone = telefone;
        this.email = email;
        this.tipo = tipo;
        this.data = data;
        this.horario = horario;
        this.nutrologo = nutrologo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomePaciente() {
        return nomePaciente;
    }

    public void setNomePaciente(String nomePaciente) {
        this.nomePaciente = nomePaciente;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public TipoConsulta getTipo() {
        return tipo;
    }

    public void setTipo(TipoConsulta tipo) {
        this.tipo = tipo;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getHorario() {
        return horario;
    }

    public void setHorario(LocalTime horario) {
        this.horario = horario;
    }

    public Nutrologo getNutrologo() {
        return nutrologo;
    }

    public void setNutrologo(Nutrologo nutrologo) {
        this.nutrologo = nutrologo;
    }
}
