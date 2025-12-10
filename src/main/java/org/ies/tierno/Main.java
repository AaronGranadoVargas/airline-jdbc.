package org.ies.tierno;

import lombok.extern.log4j.Log4j;
import org.ies.tierno.models.Cliente;
import org.ies.tierno.repositorys.ClienteRepository;
import org.ies.tierno.repositorys.VueloRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.util.Scanner;

//Inicia la aplicación Spring
@SpringBootApplication
@Log4j
public class Main {
    private static final Scanner SC = new Scanner(System.in);
    public static void main(String[] args) {
        var ctxt = SpringApplication.run(Main.class);

        //Obtén VueloRepository
        var vueloRepository = ctxt.getBean(VueloRepository.class);

        //Pide al usuario un origen y muestra los 10 vuelos más antiguos con ese origen
        log.info("Introduzca un Origen: ");
        String origen = SC.nextLine();
        vueloRepository.findTop10ByOrigenOrderByFechaSalidaAsc(origen).forEach(v -> log.info(v.toString()));


        //Obtén ClienteRepository
        var clienteRepository = ctxt.getBean(ClienteRepository.class);

        //Pide un nombre, muestra la primera (tamaño de página 5) página de clientes con ese nombre ordenados por apellidos
        log.info("Introduzca ahora un nombre: ");
        String nombre = SC.nextLine();
        Page<Cliente> pagina = clienteRepository.findByNombreContainingOrderByApellidos(nombre, PageRequest.of(0, 5));
        pagina.forEach(c -> log.info(c.toString()));


        //Pide todos los datos de un vuelo e insértalo en la base de datos usando vueloRepository


        //No existe ningun metodo

    }
}
