package com.bidaia.apihotel.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.bidaia.apihotel.entity.ParametroTourMindEntity;
@Repository
public interface ParametroTourMindRepository extends JpaRepository<ParametroTourMindEntity, Integer> {

    @Query(value = "SELECT valor FROM parametro WHERE clave = :clave AND nombre = :nombre LIMIT 1", nativeQuery = true)
    String getValor(@Param("clave") String clave, @Param("nombre") String nombre);

   @Query(value = "SELECT COUNT(*) FROM parametro WHERE clave = 'api_key' AND valor = :apiKey", nativeQuery = true)
    int countApiKey(@Param("apiKey") String apiKey);
}

