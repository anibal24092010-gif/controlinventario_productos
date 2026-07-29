package com.sena.controldeinventario.model;

// Importaciones de JPA para el mapeo con la base de datos MySQL
import jakarta.persistence.*;
// Importaciones de Bean Validation para las reglas de validación de campos
import jakarta.validation.constraints.*;
// Importación para el manejo de fechas
import java.time.LocalDate;

/**
 * Entidad que representa la tabla 'productos' en la base de datos MySQL.
 * Define la estructura del modelo de datos de la aplicación.
 */
@Entity
@Table(name = "productos")
public class Producto {

    // Clave primaria de la tabla con estrategia de autoincremento
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Campo opcional para almacenar el código de barras del producto
    private String codigo;

    // Validación: El nombre no puede estar vacío ni ser nulo
    @NotBlank(message = "El nombre del producto es obligatorio")
    @Column(nullable = false)
    private String nombre;

    // Validación: El precio es obligatorio y debe ser un valor positivo (> 0)
    @NotNull(message = "El precio es obligatorio")
    @Positive(message = "El precio debe ser mayor a cero")
    private Double precio;

    // Validación: El stock es obligatorio y no se permiten valores negativos
    @NotNull(message = "El stock es obligatorio")
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    // Categoría del producto (opcional)
    private String categoria;

    // Validación: La fecha de vencimiento es obligatoria para el control de expiración
    @NotNull(message = "La fecha de vencimiento es obligatoria")
    private LocalDate fechaVencimiento;

    /**
     * Constructor vacío requerido por JPA (Java Persistence API).
     */
    public Producto() {}

    /**
     * Constructor parametrizado para instanciar objetos Producto con sus atributos.
     */
    public Producto(String codigo, String nombre, Double precio, Integer stock, String categoria, LocalDate fechaVencimiento) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
        this.fechaVencimiento = fechaVencimiento;
    }

    // ===================================================================
    // METODOS GETTERS Y SETTERS (Encapsulamiento de atributos)
    // ===================================================================

    // Obtiene el ID único del producto
    public Long getId() {
        return id;
    }

    // Establece el ID único del producto
    public void setId(Long id) {
        this.id = id;
    }

    // Obtiene el código de barras
    public String getCodigo() {
        return codigo;
    }

    // Establece el código de barras
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    // Obtiene el nombre del producto
    public String getNombre() {
        return nombre;
    }

    // Establece el nombre del producto
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Obtiene el precio del producto
    public Double getPrecio() {
        return precio;
    }

    // Establece el precio del producto
    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    // Obtiene la cantidad disponible en inventario (stock)
    public Integer getStock() {
        return stock;
    }

    // Establece la cantidad disponible en inventario (stock)
    public void setStock(Integer stock) {
        this.stock = stock;
    }

    // Obtiene la categoría del producto
    public String getCategoria() {
        return categoria;
    }

    // Establece la categoría del producto
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    // Obtiene la fecha de vencimiento
    public LocalDate getFechaVencimiento() {
        return fechaVencimiento;
    }

    // Establece la fecha de vencimiento
    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
}