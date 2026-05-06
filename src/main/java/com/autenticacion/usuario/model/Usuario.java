package com.autenticacion.usuario.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "El nombre no puede quedar vacio")
    @Column(nullable = false, length = 50)
    private String nombre;

    @Email(message = "Por favor usar un email valido")
    @NotBlank(message = "El email no puede quedar vacio")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "La direccion no puede quedar vacio")
    @Column(nullable = false, length = 100)
    private String direccion;
    
    @NotBlank(message = "La contraseña no puede quedar vacio")
    @Column(nullable = false)
    private String contraseña;

}
