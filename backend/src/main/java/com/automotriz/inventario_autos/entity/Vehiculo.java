package com.automotriz.inventario_autos.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "vehiculo")
public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único del vehículo", example = "1")
    private Long id;

    @NotBlank(message = "El modelo es requerido")
    @Size(min = 2, max = 50, message = "El modelo debe tener entre 2 y 50 caracteres")
    @Schema(description = "Modelo del vehículo", example = "Toyota Corolla", requiredMode = Schema.RequiredMode.REQUIRED)
    private String modelo;

    @NotBlank(message = "La descripción es requerida")
    @Size(min = 2, max = 500, message = "La descripción debe tener entre 2 y 500 caracteres")
    @Schema(description = "Descripción detallada del vehículo", example = "Auto sedán confiable de 4 puertas", requiredMode = Schema.RequiredMode.REQUIRED)
    private String descripcion;

    @Min(value = 1900, message = "El año debe ser mayor o igual a 1900")
    @Max(value = 2100, message = "El año debe ser menor o igual a 2100")
    @Schema(description = "Año de fabricación", example = "2023", requiredMode = Schema.RequiredMode.REQUIRED)
    private int anio;

    @PositiveOrZero(message = "El precio de venta en USD debe ser positivo o cero")
    @Schema(description = "Precio de venta en dólares", example = "15000.0")
    private double precioVentaUSD;

    @PositiveOrZero(message = "El precio de venta en VES debe ser positivo o cero")
    @Schema(description = "Precio de venta en bolívares", example = "600000.0")
    private double precioVentaVES;

    @PositiveOrZero(message = "El precio de alquiler en USD debe ser positivo o cero")
    @Schema(description = "Precio de alquiler diario en dólares", example = "50.0")
    private double precioAlquilerUSD;

    @PositiveOrZero(message = "El precio de alquiler en VES debe ser positivo o cero")
    @Schema(description = "Precio de alquiler diario en bolívares", example = "2000.0")
    private double precioAlquilerVES;

    @Schema(description = "Tipo de motor", example = "1.8L")
    private String motor;

    @Schema(description = "Cilindrada del motor", example = "1800cc")
    private String cilindrada;

    @Schema(description = "Título o estado del vehículo", example = "Disponible")
    private String titulo;

    @NotNull(message = "La agencia es requerida")
    @ManyToOne
    @JoinColumn(name = "agencia_id")
    @Schema(description = "Agencia a la que pertenece el vehículo", requiredMode = Schema.RequiredMode.REQUIRED)
    private Agencia agencia;

    private String imagenUrl;

    // Constructores (mantén los mismos)
    public Vehiculo() {
    }

    public Vehiculo(String modelo, int anio, String cilindrada, String descripcion,
            String titulo, String motor,
            double precioAlquilerUSD, double precioAlquilerVES,
            double precioVentaUSD, double precioVentaVES,
            Agencia agencia) {
        this.modelo = modelo;
        this.anio = anio;
        this.cilindrada = cilindrada;
        this.descripcion = descripcion;
        this.titulo = titulo;
        this.motor = motor;
        this.precioAlquilerUSD = precioAlquilerUSD;
        this.precioAlquilerVES = precioAlquilerVES;
        this.precioVentaUSD = precioVentaUSD;
        this.precioVentaVES = precioVentaVES;
        this.agencia = agencia;
    }

    // Getters y Setters (mantén los mismos)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getPrecioVentaUSD() {
        return precioVentaUSD;
    }

    public void setPrecioVentaUSD(double precioVentaUSD) {
        this.precioVentaUSD = precioVentaUSD;
    }

    public double getPrecioVentaVES() {
        return precioVentaVES;
    }

    public void setPrecioVentaVES(double precioVentaVES) {
        this.precioVentaVES = precioVentaVES;
    }

    public double getPrecioAlquilerUSD() {
        return precioAlquilerUSD;
    }

    public void setPrecioAlquilerUSD(double precioAlquilerUSD) {
        this.precioAlquilerUSD = precioAlquilerUSD;
    }

    public double getPrecioAlquilerVES() {
        return precioAlquilerVES;
    }

    public void setPrecioAlquilerVES(double precioAlquilerVES) {
        this.precioAlquilerVES = precioAlquilerVES;
    }

    public String getMotor() {
        return motor;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public String getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(String cilindrada) {
        this.cilindrada = cilindrada;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Agencia getAgencia() {
        return agencia;
    }

    public void setAgencia(Agencia agencia) {
        this.agencia = agencia;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }
}