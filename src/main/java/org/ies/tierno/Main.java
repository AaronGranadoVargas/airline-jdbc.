package org.ies.tierno;

import lombok.extern.log4j.Log4j;
import org.ies.tierno.models.Cliente;
import org.ies.tierno.models.Vuelo;
import org.ies.tierno.repositorys.ClienteRepository;
import org.ies.tierno.repositorys.VueloRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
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
        log.info("Codigo:");
        String codigoVuelo = SC.nextLine();
        log.info("Origen: ");
        String origenVuelo = SC.nextLine();
        log.info("Destino: ");
        String destinoVuelo = SC.nextLine();
        log.info("Fecha de Salida: ");
        LocalDateTime fechaSalida = LocalDateTime.parse(SC.nextLine());
        log.info("Fecha de Llegada: ");
        LocalDateTime fechaLlegada = LocalDateTime.parse(SC.nextLine());
        log.info("Estado: ");
        String estadoVuelo = SC.nextLine();

        Vuelo vuelo = new Vuelo();
        vuelo.setCodigo(codigoVuelo);
        vuelo.setOrigen(origenVuelo);
        vuelo.setDestino(destinoVuelo);
        vuelo.setFecha_salida(fechaSalida);
        vuelo.setFecha_llegada(fechaLlegada);
        vuelo.setEstado(estadoVuelo);

        Vuelo guardado = vueloRepository.save(vuelo);

        //Aqui seria mejor un metodo para cuando se quiera guardar mas de 1 vuelo, creo yo vaya
    }
}
