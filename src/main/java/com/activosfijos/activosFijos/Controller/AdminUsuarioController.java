package com.activosfijos.activosFijos.Controller;

import com.activosfijos.activosFijos.Dto.PageResponseDto;
import com.activosfijos.activosFijos.Dto.adminUsuarioDto;
import com.activosfijos.activosFijos.Service.adminUsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class AdminUsuarioController {

    @Autowired
    private adminUsuarioService objetoService;

    @PreAuthorize("hasAnyRole('ADMINISTRADOR')")
    //findAll
    @GetMapping("/")
    public ResponseEntity<List<adminUsuarioDto>> findAll(){
        return new ResponseEntity<>(this.objetoService.findAll(), HttpStatus.OK);
    }

    //findById
    @GetMapping("/{id}")
    public  ResponseEntity<adminUsuarioDto> findById(@PathVariable Integer id){
        return new ResponseEntity<>(this.objetoService.findById(id), HttpStatus.OK);
    }

    //create
    @PostMapping("/")
    public ResponseEntity<adminUsuarioDto>create(@RequestBody adminUsuarioDto dto){
        /*
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();

        System.out.println("=== USUARIO QUE INTENTA CREAR ===");
        System.out.println("Username: " + auth.getName());
        System.out.println("Roles: " + auth.getAuthorities());
        System.out.println("¿Tiene rol ADMINISTRADOR? " + auth.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMINISTRADOR") ||
                        a.getAuthority().equals("ADMINISTRADOR")));
        */
        return new ResponseEntity<>(this.objetoService.create(dto), HttpStatus.CREATED);
    }

    //update
    @PutMapping("/{id}")
    public ResponseEntity<adminUsuarioDto>update(@RequestBody adminUsuarioDto dto, @PathVariable Integer id){
        return new ResponseEntity<>(this.objetoService.update(dto,id), HttpStatus.CREATED);
    }

    //delete
    @DeleteMapping("/{id}")
    public ResponseEntity<String >delete(@PathVariable Integer id){
        return new ResponseEntity<>(this.objetoService.delete(id), HttpStatus.NO_CONTENT);
    }

    //paginador y buscador

    // Endpoint con paginación
    @GetMapping("/paginated")
    public ResponseEntity<PageResponseDto<adminUsuarioDto>> findAllPaginated(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortOrder) {

        Sort sort = sortOrder.equalsIgnoreCase("asc") ?
                Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(objetoService.findAllPaginated(pageable));
    }

    // Endpoint de búsqueda con paginación
    @GetMapping("/search")
    public ResponseEntity<PageResponseDto<adminUsuarioDto>> search(
            @RequestParam(required = false) String searchTerm,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortOrder) {

        Sort sort = sortOrder.equalsIgnoreCase("asc") ?
                Sort.by(sortBy).ascending() :
                Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return ResponseEntity.ok(objetoService.searchPaginated(searchTerm, pageable));
    }

}
