package com.activosfijos.activosFijos.Controller;


import com.activosfijos.activosFijos.Dto.adminTipoIdentDto;
import com.activosfijos.activosFijos.Service.adminTipoIdentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/tipo-ident")
public class AdminTipoIdentController {

    @Autowired
    private adminTipoIdentService objetoService;

    @PreAuthorize("hasAnyRole('ADMINISTRADOR','COORDINACION' )")
    //findAll
    @GetMapping("/")
    public ResponseEntity<List<adminTipoIdentDto>>findAll(){
        return new ResponseEntity<>(this.objetoService.findAll(), HttpStatus.OK);
    }

    //findById
    @GetMapping("/{id}")
    public  ResponseEntity<adminTipoIdentDto> findById(@PathVariable Integer id){
        return new ResponseEntity<>(this.objetoService.findById(id), HttpStatus.OK);
    }

    //create
    @PostMapping("/")
    public ResponseEntity<adminTipoIdentDto>create(@RequestBody adminTipoIdentDto dto){
    return new ResponseEntity<>(this.objetoService.create(dto), HttpStatus.CREATED);
    }

    //update
    @PutMapping("/{id}")
    public ResponseEntity<adminTipoIdentDto>update(@RequestBody adminTipoIdentDto dto, @PathVariable Integer id){
        return new ResponseEntity<>(this.objetoService.update(dto,id), HttpStatus.CREATED);
    }

    //delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String >delete(@PathVariable Integer id){
        return new ResponseEntity<>(this.objetoService.delete(id), HttpStatus.NO_CONTENT);
    }

}
