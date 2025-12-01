package org.ies.tierno.repositorys;

import org.ies.tierno.models.Pasajero;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;

public interface PasajeroRepository extends PagingAndSortingRepository<Pasajero, Integer> {

        //Dado un origen y un destino, lista todos los pasajeros de vuelos con ese origen y ese destino.
        @Query("""
                
                """)
    List<Pasajero> findBYOrigenAndDestino();


}
