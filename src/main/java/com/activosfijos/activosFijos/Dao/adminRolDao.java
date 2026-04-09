package com.activosfijos.activosFijos.Dao;

import com.activosfijos.activosFijos.Model.adminRol;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface adminRolDao extends JpaRepository<adminRol, Integer> {
}
