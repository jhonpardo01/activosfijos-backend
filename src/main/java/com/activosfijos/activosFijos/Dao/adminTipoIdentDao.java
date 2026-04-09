package com.activosfijos.activosFijos.Dao;

import com.activosfijos.activosFijos.Model.adminTipoIdentificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface adminTipoIdentDao extends JpaRepository<adminTipoIdentificacion, Integer> {
}
