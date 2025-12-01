package org.ies.tierno.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {
    private Integer id;
    private String nif;
    private String nombre;
    private String apellidos;
    private String email;
    private LocalDate fecha_nacimiento;
}
