package com.nutrologia.agendamento.repository;

import com.nutrologia.agendamento.entity.Nutrologo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface NutrologoRepository extends JpaRepository<Nutrologo, Long> {
    Optional<Nutrologo> findByEmail(String email);
    boolean existsByEmail(String email);
    boolean existsByCrm(String crm);
}
