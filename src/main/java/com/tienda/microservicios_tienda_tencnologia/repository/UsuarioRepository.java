package com.tienda.microservicios_tienda_tencnologia.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import com.tienda.microservicios_tienda_tencnologia.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    //metodo para buscar por email unique
    Optional<Usuario> findByEmail(String email);

    //metodos adicionales para buscar por nombre o rol
    Optional<Usuario> findByNombre(String nombre);
    Optional<Usuario> findByRol(String rol);
}
