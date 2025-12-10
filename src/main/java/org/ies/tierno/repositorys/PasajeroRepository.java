package org.ies.tierno.repositorys;

import org.ies.tierno.models.Pasajero;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PasajeroRepository extends PagingAndSortingRepository<Pasajero, Integer> {

    //Dado un origen y un destino, lista todos los pasajeros de vuelos con ese origen y ese destino.
    @Query("""
            SELECT p
            FROM pasajero p
            WHERE p.vuelo_id IN(
                        SELECT id
                        FROM vuelo v
                        WHERE v.origen = :origen AND v.destino = :destino)
            """)
    List<Pasajero> findBYOrigenAndDestino(@Param("origen") String origen, @Param("destino") String destino);


}
