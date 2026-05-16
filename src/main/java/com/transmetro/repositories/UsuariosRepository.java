/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.transmetro.repositories;

import com.transmetro.models.Usuarios;
import com.transmetro.projections.getDatosUsuarioProjection;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

/**
 *
 * @author Pablo
 */
@Repository
public interface UsuariosRepository extends JpaRepository<Usuarios, Long> {

    boolean existsByUsuario(String usuario);

    boolean existsByNumeroEmpleado(String numeroEmpleado);

    Optional<Usuarios> findByUsuario(String usuario);

    @Query(value = "select \r\n" + 
            "u.nombre_completo as nombreCompleto,\r\n" + 
            "u.correo as correo\r\n" + 
            "from transmetro_schema.usuarios u where u.id_usuario =:idUser", nativeQuery = true)
    public getDatosUsuarioProjection getDatosUsuario(Integer idUser);
}
