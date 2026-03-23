package com.tienda.microservicios_tienda_tencnologia.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;



//nuevos imports
import com.tienda.microservicios_tienda_tencnologia.model.Usuario;
import com.tienda.microservicios_tienda_tencnologia.repository.UsuarioRepository;
import org.springframework.http.HttpStatus;


@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository;


    //GET usuarios->listar todos los usuarios 
    @GetMapping
    public List<Usuario> listar() {
        return repository.findAll();
    }

    //GET usuarios ->listar los usuarios por{id}
    /*
    *@GetMapping
    */
    @GetMapping("/{id}")
    public ResponseEntity<Usuario> getUsuarioById(@PathVariable Long id)
    {
        Optional<Usuario> usuario = repository.findById(id);
        if(usuario.isPresent()){
            return ResponseEntity.ok(usuario.get());
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }

    }
    //POST usuarios->ingresar un nuevo usuario verificar email unico
    /*
    *@PostMapping
    */
    @PostMapping
    public ResponseEntity<?> createUsuario(@RequestBody Usuario usuario)
    {
        if(repository.findByEmail(usuario.getEmail()).isPresent()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body("Error:el email ya existe");
        }
        Usuario nuevoUsuario = repository.save(usuario);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);    
    }

    //
    // PUT /usuarios/{id} → Actualizar un usuario existente
    @PutMapping("/{id}")
    public ResponseEntity<?> updateUsuario(@PathVariable Long id, @RequestBody Usuario usuarioDetalles) {
        Optional<Usuario> usuarioOptional = repository.findById(id);
        if (!usuarioOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error: Usuario no encontrado");
        }

        Usuario usuario = usuarioOptional.get();
        usuario.setNombre(usuarioDetalles.getNombre());
        usuario.setEmail(usuarioDetalles.getEmail());
        usuario.setPassword(usuarioDetalles.getPassword());
        usuario.setRol(usuarioDetalles.getRol());
        usuario.setEstado(usuarioDetalles.getEstado());

        Usuario usuarioActualizado = repository.save(usuario);
        return ResponseEntity.ok(usuarioActualizado);
    }

    // DELETE /usuarios/{id} → Eliminar un usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUsuario(@PathVariable Long id) {
        if (!repository.findById(id).isPresent()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error: Usuario no encontrado");
        }
        repository.deleteById(id);
        return ResponseEntity.ok("Usuario eliminado correctamente");
    }
}
 
