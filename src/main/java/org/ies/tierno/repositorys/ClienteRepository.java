package org.ies.tierno.repositorys;

import org.ies.tierno.models.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.PagingAndSortingRepository;

import java.util.List;

public interface ClienteRepository extends PagingAndSortingRepository<Cliente, Integer> {

    //Dado un nombre, lista los clientes que contengan el parámetro en su nombre. Por ejemplo, si se pasa "José" debe devolver quien se llame "José Antonio" o "Antonio José". Devuelve el resultado paginado
    Page<Cliente> findByNombreContainingOrderByApellidos(String name, Pageable pageable);


    //Elimina todos los clientes que no sean pasajero de ningún vuelo.
    @Modifying
    @Query("""
             DELETE FROM Cliente c
             WHERE c.id NOT IN (
                SELECT p.cliente.id
                FROM Pasajero p)
            """)
    void deleteByEmptyVuelo();
}
