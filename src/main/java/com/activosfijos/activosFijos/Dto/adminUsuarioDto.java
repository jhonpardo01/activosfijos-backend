// ===== ARCHIVO: adminUsuarioDto.java =====
// Ubicación: com.activosfijos.activosFijos.Dto.adminUsuarioDto

package com.activosfijos.activosFijos.Dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class adminUsuarioDto {

    //  PRIMERO: Los campos (atributos)
    private Integer id;
    private String primerNombre;
    private String segundoNombre;
    private String primerApellido;
    private String segundoApellido;
    private String numeroIdentificacion;
    private String telefono;
    private String correo;
    private String username;
    private String password;
    private LocalDateTime fechaCreacion;
    private Boolean activo;

    private adminRolDto rol;
    private adminTipoIdentDto tipoIdentificacion;

  /*
    private Integer idRol;
    private Integer idTipoIdentificacion;
*/
    /*
      //Información extra
    private String nombreRol;
    private String nombreTipoIdentificacion;
    */

}