package com.nutrologia.agendamento.service;

import com.nutrologia.agendamento.dto.CadastroNutrologoDTO;
import com.nutrologia.agendamento.dto.LoginDTO;
import com.nutrologia.agendamento.dto.TokenDTO;
import com.nutrologia.agendamento.entity.Nutrologo;
import com.nutrologia.agendamento.repository.NutrologoRepository;
import com.nutrologia.agendamento.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NutrologoService {

    private final NutrologoRepository nutrologoRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public Nutrologo cadastrar(CadastroNutrologoDTO dto) {
        if (nutrologoRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email já cadastrado");
        }
        if (nutrologoRepository.existsByCrm(dto.getCrm())) {
            throw new RuntimeException("CRM já cadastrado");
        }

        Nutrologo nutrologo = new Nutrologo();
        nutrologo.setNome(dto.getNome());
        nutrologo.setEmail(dto.getEmail());
        nutrologo.setSenha(passwordEncoder.encode(dto.getSenha()));
        nutrologo.setCrm(dto.getCrm());

        return nutrologoRepository.save(nutrologo);
    }

    public TokenDTO login(LoginDTO dto) {
        Nutrologo nutrologo = nutrologoRepository.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("Credenciais inválidas"));

        if (!passwordEncoder.matches(dto.getSenha(), nutrologo.getSenha())) {
            throw new RuntimeException("Credenciais inválidas");
        }

        String token = jwtService.gerarToken(nutrologo.getEmail());
        return new TokenDTO(token, "Bearer", nutrologo.getEmail(), nutrologo.getNome());
    }

    public Nutrologo buscarPorEmail(String email) {
        return nutrologoRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Nutrólogo não encontrado"));
    }
}
