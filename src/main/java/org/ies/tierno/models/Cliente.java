package org.ies.tierno.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("cliente")
public class Cliente {
    @Id
    private Long id;
    private String nif;
    private String nombre;
    private String apellidos;
    private String email;
    private LocalDate fecha_nacimiento;
}
