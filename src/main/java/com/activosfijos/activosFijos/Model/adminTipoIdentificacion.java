package com.activosfijos.activosFijos.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Builder
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

@Table(schema = "Administracion", name = "TIPO_IDENTIFICACION")
public class adminTipoIdentificacion implements Serializable {

    @Id
    @Column(name="ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="ABREVIATURA")
    private String abreviatura;

    @Column(name="TIPO_DOCUMENTO", nullable = false, length = 50)
    private String tipoDocumento;

}
