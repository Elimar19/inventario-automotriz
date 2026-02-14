package com.automotriz.inventario_autos.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "agencia")
public class Agencia {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único de la agencia", example = "1")
    private Long id;

    @NotBlank(message = "El nombre es requerido")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Schema(description = "Nombre de la agencia", example = "Agencia Central", requiredMode = Schema.RequiredMode.REQUIRED)
    private String nombre;

    @NotBlank(message = "La ubicación es requerida")
    @Size(min = 5, max = 200, message = "La ubicación debe tener entre 5 y 200 caracteres")
    @Schema(description = "Dirección de la agencia", example = "Caracas, Av. Principal", requiredMode = Schema.RequiredMode.REQUIRED)
    private String ubicacion;

    @NotBlank(message = "Los medios de pago son requeridos")
    @Size(min = 5, max = 500, message = "Los medios de pago deben tener entre 5 y 500 caracteres")
    @Schema(description = "Medios de pago aceptados", example = "Efectivo, Tarjeta, Transferencia", requiredMode = Schema.RequiredMode.REQUIRED)
    private String mediosPago;

    // Constructor vacío (necesario para JPA)
    public Agencia() {}

    // Constructor completo
    public Agencia(String nombre, String ubicacion, String mediosPago) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.mediosPago = mediosPago;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public String getMediosPago() { return mediosPago; }
    public void setMediosPago(String mediosPago) { this.mediosPago = mediosPago; }
}