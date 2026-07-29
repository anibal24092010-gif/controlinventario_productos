// Define el paquete de la capa de servicio.
package com.sena.controldeinventario.service;

// Importa el modelo de entidad Producto.
import com.sena.controldeinventario.model.Producto;

// Importa la interfaz List para manejar colecciones de datos.
import java.util.List;

// Importa la clase Optional para retornos de datos seguros.
import java.util.Optional;

// Define la interfaz con los contratos de negocio del modulo de inventario.
public interface ProductoService {

    // Firma del método encargado de obtener la lista completa de productos.
    List<Producto> listarTodos();

    // Firma del método encargado de consultar un producto según su identificador único.
    Optional<Producto> obtenerPorId(Long id);

    // Firma del método encargado de guardar o actualizar la información de un producto.
    Producto guardar(Producto producto);

    // Firma del método encargado de eliminar un registro según su ID.
    void eliminar(Long id);
}