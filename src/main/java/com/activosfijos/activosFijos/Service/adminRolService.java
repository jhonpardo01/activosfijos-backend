package com.activosfijos.activosFijos.Service;

//1.importamos el modelo
import com.activosfijos.activosFijos.Dto.adminRolDto;
import com.activosfijos.activosFijos.Model.adminRol;

//2. importamos la clase list para obterner los registros
//de la consulta select
import java.util.List;


public interface adminRolService {
    List<adminRolDto> findAll();
    adminRolDto findById(Integer id);
    adminRolDto create(adminRolDto dto);
    adminRolDto update(adminRolDto dto, Integer id);
    String delete(Integer id);
}
