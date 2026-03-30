package cl.duoc.registro.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Cliente {

    @NotBlank(message = "Nombre no puede estar vacio")
    @NotNull(message = "Nombre no debe ser null")
    private String nombre;

    @NotBlank(message = "El correo no puede estar vacio")
    @NotNull(message = "El correo no debe ser null")
    private String correo;


    @NotNull(message = "La edad no debe ser null")
    private int edad;
}