package com.empresa.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

import com.empresa.entity.Estancia;

public interface EstanciaRepository extends JpaRepository<Estancia, Integer> {
    @Query("select e from Estancia e where (:a is null or e.reserva.idReserva = :a) and (:b is null or e.estadoEstancia.idDataCatalogo = :b)")
    List<Estancia> consultar(@Param("a") Integer a, @Param("b") Integer b);
    @Query("select e.estadoEstancia.descripcion, count(e) from Estancia e group by e.estadoEstancia.descripcion")
    List<Object[]> reporte();
}
