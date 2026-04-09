package com.activosfijos.activosFijos.Dto;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class adminRolDto {

    private Integer id;
    private String descripcion;

}
