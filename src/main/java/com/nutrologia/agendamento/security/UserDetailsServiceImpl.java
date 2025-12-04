package com.nutrologia.agendamento.security;

import com.nutrologia.agendamento.entity.Nutrologo;
import com.nutrologia.agendamento.repository.NutrologoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {

    private final NutrologoRepository nutrologoRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Nutrologo nutrologo = nutrologoRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + email));

        return new User(
                nutrologo.getEmail(),
                nutrologo.getSenha(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_NUTROLOGO"))
        );
    }
}
