package com.activosfijos.activosFijos.Dto;

import com.activosfijos.activosFijos.Model.adminRol;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class adminTipoIdentDto {

    private Integer id;
    private String abreviatura;
    private String tipoDocumento;


}