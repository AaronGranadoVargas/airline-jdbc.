package org.ies.tierno.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("pasajero")
public class Pasajero {
    @Id
    private Long id;
    private Long cliente_id;
    private Long vuelo_id;
    private int asiento;
}
