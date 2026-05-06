package cl.duoc.api_hospital.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
@Entity
@Table(name = "Pacientes")
public class Paciente {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private long id;

    @NotBlank(message = "El nombre no puede estar vacio")
    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    @Min(value = 1, message = "La gravedad debe estar entre 1 y 5")
    @Max(value = 5, message = "La gravedad debe estar entre 1 y 5")
    private int gravedad;



}
