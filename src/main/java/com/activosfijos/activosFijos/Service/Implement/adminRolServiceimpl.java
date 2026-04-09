package com.activosfijos.activosFijos.Service.Implement;

import com.activosfijos.activosFijos.Dao.adminRolDao;
import com.activosfijos.activosFijos.Dto.adminRolDto;
import com.activosfijos.activosFijos.Model.adminRol;
import com.activosfijos.activosFijos.Service.adminRolService;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class adminRolServiceimpl implements adminRolService {

    @Autowired
    private adminRolDao objetoDao;

    private ModelMapper modelMapper = new ModelMapper();

    // ===== FIND ALL =====
    @Override
    public List<adminRolDto> findAll() {
        return objetoDao.findAll()
                .stream()
                .map(rol -> modelMapper.map(rol, adminRolDto.class))
                .collect(Collectors.toList());
    }

    // ===== FIND BY ID =====
    @Override
    public adminRolDto findById(Integer id) {

        adminRol rol = objetoDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        return modelMapper.map(rol, adminRolDto.class);
    }

    // ===== CREATE (SAVE) =====
    @Override
    public adminRolDto create(adminRolDto dto) {

        adminRol rol = modelMapper.map(dto, adminRol.class);

        adminRol guardado = objetoDao.save(rol);

        return modelMapper.map(guardado, adminRolDto.class);
    }

    // ===== UPDATE (SAVE) =====
    @Override
    public adminRolDto update(adminRolDto dto, Integer id) {

        adminRol rol = objetoDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        rol.setDescripcion(dto.getDescripcion());

        adminRol actualizado = objetoDao.save(rol);

        return modelMapper.map(actualizado, adminRolDto.class);
    }

    // ===== DELETE =====
    @Override
    public String delete(Integer id) {

        adminRol rol = objetoDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        objetoDao.delete(rol);

        return "Rol con ID " + id + " eliminado correctamente";
    }
}