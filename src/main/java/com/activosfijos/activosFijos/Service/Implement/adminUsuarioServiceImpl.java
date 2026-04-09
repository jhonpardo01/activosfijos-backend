package com.activosfijos.activosFijos.Service.Implement;

import com.activosfijos.activosFijos.Dao.adminRolDao;
import com.activosfijos.activosFijos.Dao.adminTipoIdentDao;
import com.activosfijos.activosFijos.Dao.adminUsuarioDao;
import com.activosfijos.activosFijos.Dto.*;
import com.activosfijos.activosFijos.Model.adminRol;
import com.activosfijos.activosFijos.Model.adminTipoIdentificacion;
import com.activosfijos.activosFijos.Model.adminUsuario;
import com.activosfijos.activosFijos.Service.JwtService;
import com.activosfijos.activosFijos.Service.adminUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.activosfijos.activosFijos.Dto.PageResponseDto;
import com.activosfijos.activosFijos.Dto.adminUsuarioDto;
import org.springframework.data.domain.Pageable;


import java.util.List;




@Service
public class adminUsuarioServiceImpl implements adminUsuarioService {

    @Autowired
    private adminUsuarioDao usuarioDao;

    @Autowired
    private adminTipoIdentDao tipoIdentDao;

    @Autowired
    private adminRolDao rolDao;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    //Convetir de entity a dto
    private adminUsuarioDto convertToDto(adminUsuario usuario){


        return  adminUsuarioDto.builder()
                .id(usuario.getId())
                .primerNombre(usuario.getPrimerNombre())
                .segundoNombre(usuario.getSegundoNombre())
                .primerApellido(usuario.getPrimerApellido())
                .segundoApellido(usuario.getSegundoApellido())
                .numeroIdentificacion(usuario.getNumeroIdentificacion())
                .telefono(usuario.getTelefono())
                .correo(usuario.getCorreo())
                .username(usuario.getUsername())
                .activo(usuario.getActivo())

                //objetos
                .rol(
                        adminRolDto.builder()
                                .id(usuario.getRol().getId())
                                .descripcion(usuario.getRol().getDescripcion())
                                .build()

                ).tipoIdentificacion(
                            adminTipoIdentDto.builder()
                                    .id(usuario.getTipoIdentificacion().getId())
                                    .abreviatura(usuario.getTipoIdentificacion().getAbreviatura())
                                    .tipoDocumento(usuario.getTipoIdentificacion().getTipoDocumento())
                                    .build()
                )

                .build();

    }

    //convertir de dto a entity
    private adminUsuario convertToEntity(adminUsuarioDto dto){


        adminUsuario data = new adminUsuario();

        data.setPrimerNombre(dto.getPrimerNombre());
        data.setSegundoNombre(dto.getSegundoNombre());
        data.setPrimerApellido(dto.getPrimerApellido());
        data.setSegundoApellido(dto.getSegundoApellido());
        data.setNumeroIdentificacion(dto.getNumeroIdentificacion());
        data.setTelefono(dto.getTelefono());
        data.setCorreo(dto.getCorreo());
        data.setUsername(dto.getUsername());
        data.setPassword(dto.getPassword());
        data.setActivo(dto.getActivo());



        adminRol rol = rolDao.findById(dto.getRol().getId())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        adminTipoIdentificacion tipoIdentificacion = tipoIdentDao.findById(dto.getTipoIdentificacion().getId())
                .orElseThrow(() -> new RuntimeException("tipo Identificacion no encontrado"));

        data.setRol(rol);
        data.setTipoIdentificacion(tipoIdentificacion);

        return data;
    }

    //fingall
    @Override
    public List<adminUsuarioDto> findAll() {

        return usuarioDao.findAll()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    //findById
    @Override
    public adminUsuarioDto findById(Integer id) {

        adminUsuario usuario = usuarioDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        return convertToDto(usuario);
    }

    //create
    @Override
    public adminUsuarioDto create(adminUsuarioDto dto) {

        adminUsuario usuario = convertToEntity(dto);

        System.out.println("PASSWORD: " + dto.getPassword());
        //incriptar contraseña
        String passwordPlano = usuario.getPassword();

        if (dto.getPassword() != null && !dto.getPassword().isEmpty()) {
            usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        adminUsuario guardado = usuarioDao.save(usuario);

        return convertToDto(guardado);
    }

    //update
    @Override
    public adminUsuarioDto update(adminUsuarioDto dto, Integer id) {

        adminUsuario usuario = usuarioDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuario.setPrimerNombre(dto.getPrimerNombre());
        usuario.setSegundoNombre(dto.getSegundoNombre());
        usuario.setPrimerApellido(dto.getPrimerApellido());
        usuario.setSegundoApellido(dto.getSegundoApellido());
        usuario.setNumeroIdentificacion(dto.getNumeroIdentificacion());
        usuario.setTelefono(dto.getTelefono());
        usuario.setCorreo(dto.getCorreo());
        usuario.setUsername(dto.getUsername());

        if(dto.getPassword() != null && !dto.getPassword().isEmpty()){
            usuario.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        if(dto.getActivo() != null){
            usuario.setActivo(dto.getActivo());
        }

        adminTipoIdentificacion tipoIdent =
                tipoIdentDao.findById(dto.getTipoIdentificacion().getId())
                        .orElseThrow(() -> new RuntimeException("Tipo Identificación no existe"));

        adminRol rol =
                rolDao.findById(dto.getRol().getId())
                        .orElseThrow(() -> new RuntimeException("Rol no existe"));

        usuario.setTipoIdentificacion(tipoIdent);
        usuario.setRol(rol);

        adminUsuario actualizado = usuarioDao.save(usuario);

        return convertToDto(actualizado);
    }

    //delete
    @Override
    public String delete(Integer id) {

        adminUsuario usuario = usuarioDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        usuarioDao.delete(usuario);

        return "Usuario eliminado correctamente";
    }



    @Override
    public PageResponseDto<adminUsuarioDto> findAllPaginated(Pageable pageable) {
        Page<adminUsuario> page = usuarioDao.findAll(pageable);

        List<adminUsuarioDto> content = page.getContent()
                .stream()
                .map(this::convertToDto)
                .toList();

        return PageResponseDto.<adminUsuarioDto>builder()
                .content(content)
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .first(page.isFirst())
                .build();
    }

    @Override
    public PageResponseDto<adminUsuarioDto> searchPaginated(String searchTerm, Pageable pageable) {
        Page<adminUsuario> page;

        if (searchTerm != null && !searchTerm.trim().isEmpty()) {
            // Búsqueda por múltiples campos
            page = usuarioDao.findByUsernameContainingIgnoreCaseOrPrimerNombreContainingIgnoreCaseOrPrimerApellidoContainingIgnoreCaseOrCorreoContainingIgnoreCaseOrNumeroIdentificacionContaining(
                    searchTerm, searchTerm, searchTerm, searchTerm, searchTerm, pageable);
        } else {
            page = usuarioDao.findAll(pageable);
        }

        List<adminUsuarioDto> content = page.getContent()
                .stream()
                .map(this::convertToDto)
                .toList();

        return PageResponseDto.<adminUsuarioDto>builder()
                .content(content)
                .pageNumber(page.getNumber())
                .pageSize(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .last(page.isLast())
                .first(page.isFirst())
                .build();
    }

}

