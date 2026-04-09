package com.activosfijos.activosFijos.Service;

import com.activosfijos.activosFijos.Dto.adminTipoIdentDto;
import java.util.List;

public interface adminTipoIdentService {
    List<adminTipoIdentDto> findAll();
    adminTipoIdentDto findById(Integer id);
    adminTipoIdentDto create(adminTipoIdentDto dto);
    adminTipoIdentDto update(adminTipoIdentDto dto, Integer id);
    String delete(Integer id);
}