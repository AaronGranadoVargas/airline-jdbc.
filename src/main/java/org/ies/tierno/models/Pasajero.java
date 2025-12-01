package org.ies.tierno.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pasajero {
    private Integer id;
    private int vuelo_id;
    private int asiento;

}
