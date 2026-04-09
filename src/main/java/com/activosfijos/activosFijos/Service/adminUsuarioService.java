package com.activosfijos.activosFijos.Service;


import com.activosfijos.activosFijos.Dto.PageResponseDto;
import com.activosfijos.activosFijos.Dto.adminUsuarioDto;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface adminUsuarioService {
    List<adminUsuarioDto> findAll();
    adminUsuarioDto findById(Integer id);
    adminUsuarioDto create(adminUsuarioDto dto);
    adminUsuarioDto update(adminUsuarioDto dto, Integer id);
    String delete(Integer id);

    //metodo de paginador
    PageResponseDto<adminUsuarioDto> findAllPaginated(Pageable pageable);

    //metodo de filtro
    PageResponseDto<adminUsuarioDto> searchPaginated(String searchTerm, Pageable pageable);
}
