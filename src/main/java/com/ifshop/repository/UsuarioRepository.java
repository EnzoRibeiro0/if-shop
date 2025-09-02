package com.ifshop.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

import com.ifshop.model.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, String>{
    
    UserDetails findByEmail(String email);

    Optional<Usuario> findById(String id); 

}
