package com.activosfijos.activosFijos.Model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(schema = "Administracion", name = "USUARIO")
public class adminUsuario {

    @Id
    @Column(name="ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="PRIMER_NOMBRE", nullable = false)
    private String primerNombre;

    @Column(name="SEGUNDO_NOMBRE")
    private String segundoNombre;

    @Column(name="PRIMER_APELLIDO", nullable = false)
    private String primerApellido;

    @Column(name="SEGUNDO_APELLIDO")
    private String segundoApellido;

    @Column(name="NUMERO_IDENTIFICACION", nullable = false)
    private String numeroIdentificacion;

    @Column(name="TELEFONO", nullable = false)
    private String telefono;

    @Column(name="CORREO")
    private String correo;

    @Column(name="USERNAME", nullable = false)
    private String username;

    @Column(name="PASSWORD_HASH")
    private String password;

    @Column(name="FECHA_CREACION", insertable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name="ACTIVO", insertable = false)
    private Boolean activo;

    @ManyToOne
    @JoinColumn(name="ID_ROL", referencedColumnName = "ID_ROL", nullable = false)
    private adminRol Rol;

    @ManyToOne
    @JoinColumn(name="TIPO_IDENTIFICACION", referencedColumnName = "ID", nullable = false)
    private  adminTipoIdentificacion tipoIdentificacion;

}
