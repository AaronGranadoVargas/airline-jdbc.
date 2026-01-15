package org.ies.tierno.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("vuelo")
public class Vuelo {
    @Id
    private Long id;
    private String codigo;
    private String origen;
    private String destino;
    private LocalDateTime fecha_salida;
    private LocalDateTime fecha_llegada;
    private String estado;

    public Vuelo(String codigoVuelo, String origenVuelo, String destinoVuelo, LocalDateTime fechaSalida, LocalDateTime fechaLlegada, String estadoVuelo) {
        this.codigo = codigoVuelo;
        this.origen = origenVuelo;
        this.destino = destinoVuelo;
        this.fecha_salida = fechaSalida;
        this.fecha_llegada = fechaLlegada;
        this.estado = estadoVuelo;
    }
}
