package org.ies.tierno.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Vuelo {
    private Integer id;
    private String codigo;
    private String origen;
    private String destino;
    private LocalDateTime fecha_salida;
    private LocalDateTime fecha_llegada;
    private String estado;
}
