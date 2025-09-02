package com.ifshop.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.ifshop.exceptions.Exceptions;
import com.ifshop.model.entity.Usuario;
import com.ifshop.repository.UsuarioRepository;

@Service
public class AuthorizationService implements UserDetailsService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        Usuario usuario = ((Usuario) usuarioRepository.findByEmail(username));

        if (!usuario.isEnabled()) {
            throw new Exceptions(HttpStatus.FORBIDDEN, "Usuário inativo");
        }

        return usuario;
    }

}
