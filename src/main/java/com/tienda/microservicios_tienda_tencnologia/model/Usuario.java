package com.tienda.microservicios_tienda_tencnologia.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String email;
    private String password;
    private String rol;
    private String estado;
    
    

    //constructor vacio
    public Usuario(){}

    //constructor con todos los campos excepto id
    /*
    *parametros
    */
    public Usuario(
        String nombre,
        String email,
        String password,
        String rol,
        String estado
    ){
        this.nombre = nombre;
        this.email = email;
        this.password = password;
        this.rol = rol;
        this.estado = estado;
    }


    //columnas
    @Column(name = "FECHA_CREACION")
    private Date fechaCreacion;

    // getters y setters
    
    //get
    public String getNombre()
    {
        return nombre;
    }
    public String getEmail()
    {
        return email;
    }
    public String getPassword()
    {
        return password;
    }
    public String getRol()
    {
        return rol;
    }
    public String getEstado()
    {
        return estado;
    }

    //set
    //nombre; email; password; rol; estado
    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }
    public void setEmail(String email)
    {
        this.email= email;
    }
    public void setPassword(String password)
    {
        this.password = password;
    }
    public void setRol(String rol)
    {
        this.rol = rol;
    }
    public void setEstado(String estado)
    {
        this.estado = estado;
    }
}