package com.activosfijos.activosFijos.Service.Implement;

import com.activosfijos.activosFijos.Dao.adminTipoIdentDao;
import com.activosfijos.activosFijos.Dto.adminRolDto;
import com.activosfijos.activosFijos.Model.adminTipoIdentificacion;
import com.activosfijos.activosFijos.Service.adminTipoIdentService;
import com.activosfijos.activosFijos.Dto.adminTipoIdentDto;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class adminTipoIdentServiceImpl implements adminTipoIdentService {

    @Autowired
    private adminTipoIdentDao objetoDao;

    private ModelMapper modelMapper = new ModelMapper();

    // ===== FIND ALL =====
    @Override
    public List<adminTipoIdentDto> findAll() {
        return objetoDao.findAll()
                .stream()
                .map(dato -> modelMapper.map(dato, adminTipoIdentDto.class))
                .collect(Collectors.toList());
    }

    // ===== FIND BY ID =====
    @Override
    public adminTipoIdentDto findById(Integer id) {

        adminTipoIdentificacion dato = objetoDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo Identificación no encontrado"));

        return modelMapper.map(dato, adminTipoIdentDto.class);
    }

    // ===== CREATE (SAVE) =====
    @Override
    public adminTipoIdentDto create(adminTipoIdentDto dto) {

        adminTipoIdentificacion dato = modelMapper.map(dto, adminTipoIdentificacion.class);

        adminTipoIdentificacion guardado = objetoDao.save(dato);

        return modelMapper.map(guardado, adminTipoIdentDto.class);
    }

    // ===== UPDATE (SAVE) =====
    @Override
    public adminTipoIdentDto update(adminTipoIdentDto dto, Integer id) {

        adminTipoIdentificacion dato = objetoDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        dato.setAbreviatura(dto.getAbreviatura());
        dato.setTipoDocumento(dto.getTipoDocumento());

        adminTipoIdentificacion actualizado = objetoDao.save(dato);

        return modelMapper.map(actualizado, adminTipoIdentDto.class);
    }

    // ===== DELETE =====
    @Override
    public String delete(Integer id) {

        adminTipoIdentificacion dato = objetoDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        objetoDao.delete(dato);

        return "Rol con ID " + id + " eliminado correctamente";
    }
}