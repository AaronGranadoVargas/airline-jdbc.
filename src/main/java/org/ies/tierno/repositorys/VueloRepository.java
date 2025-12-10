package org.ies.tierno.repositorys;

import org.ies.tierno.models.Vuelo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface VueloRepository extends PagingAndSortingRepository<Vuelo, Integer> {


    //Dado un origen, un destino y una fecha, devuelve los vuelos con ese origen y destino cuya fecha de salida sea posteriores a la fecha del tercer parámetro. Devuelve el resultado paginado
    Page<Vuelo> findByOrigenAndDestinoAndFechaSalidaAfter(String origen, String destino, LocalDateTime fecha_salida, Pageable pageable);


    //Dado un origen, devuelve los 10 vuelos más antiguos con ese origen
    List<Vuelo> findTop10ByOrigenOrderByFechaSalidaAsc(String origen);


    //Dado un nif, devuelve todos los vuelos en los que es pasajero este cliente
    @Query("""
            SELECT v.*
            FROM vuelo v
            WHERE v.id IN (
                SELECT p.vuelo_id
                FROM pasajero p
                JOIN cliente c ON c.id = p.cliente_id
                WHERE c.id = :nif
            )
            """)
    List<Vuelo> findByNif(@Param("nif") String nif);


    //Elimina los vuelos que no tienen pasajeros.
    @Modifying
    @Query("""
            DELETE FROM vuelo
            WHERE id NOT IN (
                SELECT DISTINCT vuelo_id
                FROM pasajero
            )
            """)
    void deleteVueloNoPasajero();

    Vuelo save(Vuelo vuelo);
}