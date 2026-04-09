package com.activosfijos.activosFijos.Dao;

import com.activosfijos.activosFijos.Model.adminUsuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

@Repository
public interface adminUsuarioDao extends JpaRepository<adminUsuario, Integer> {
    Optional<adminUsuario> findByUsername(String username);

    // Método para búsqueda paginada por múltiples campos
    Page<adminUsuario> findByUsernameContainingIgnoreCaseOrPrimerNombreContainingIgnoreCaseOrPrimerApellidoContainingIgnoreCaseOrCorreoContainingIgnoreCaseOrNumeroIdentificacionContaining(
            String username,
            String primerNombre,
            String primerApellido,
            String correo,
            String numeroIdentificacion,
            Pageable pageable);

    /* Opcional: Si necesitas búsqueda más avanzada con JPQL
    @Query("SELECT u FROM administracion.Usuario u WHERE " +
            "LOWER(u.USERNAME) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(u.PRIMER_NOMBRE) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(u.PRIMER_APELLIDO) LIKE LOWER(CONCAT('%', :searchTerm, '%')) OR " +
            "LOWER(u.CORREO) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    Page<adminUsuario> searchByTerm(@Param("searchTerm") String searchTerm, Pageable pageable);
    */
}
