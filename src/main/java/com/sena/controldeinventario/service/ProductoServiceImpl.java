// Define el paquete de la implementación del servicio.
package com.sena.controldeinventario.service;

// Importa la clase entidad Producto.
import com.sena.controldeinventario.model.Producto;

// Importa la interfaz ProductoRepository para interactuar con la base de datos MySQL.
import com.sena.controldeinventario.repository.ProductoRepository;

// Importa Autowired para inyección de dependencias de Spring.
import org.springframework.beans.factory.annotation.Autowired;

// Importa la anotación Service para marcar la clase como componente de lógica de negocio.
import org.springframework.stereotype.Service;

// Importa Transactional para gestionar transacciones en MySQL.
import org.springframework.transaction.annotation.Transactional;

// Importa la clase List de Java.
import java.util.List;

// Importa la clase Optional de Java.
import java.util.Optional;

// Marca la clase como componente de servicio del framework Spring.
@Service

// Implementa la interfaz ProductoService.
public class ProductoServiceImpl implements ProductoService {

    // Inyecta automáticamente la instancia del repositorio para comunicarse con MySQL.
    @Autowired
    private ProductoRepository productoRepository;

    // Sobrescribe el método de la interfaz para obtener la lista de productos.
    @Override
    
    // Inicia una transacción SQL en modo de solo lectura.
    @Transactional(readOnly = true)
    public List<Producto> listarTodos() {
        // Ejecuta el método findAll() de Spring Data JPA (SELECT * FROM productos).
        return productoRepository.findAll();
    }

    // Sobrescribe el método para buscar un producto según su ID.
    @Override
    
    // Aplica transacción SQL en modo lectura.
    @Transactional(readOnly = true)
    public Optional<Producto> obtenerPorId(Long id) {
        // Busca el registro en MySQL mediante su llave primaria.
        return productoRepository.findById(id);
    }

    // Sobrescribe el método para guardar o registrar un nuevo producto.
    @Override
    
    // Inicia una transacción SQL de escritura (insert/update).
    @Transactional
    public Producto guardar(Producto producto) {
        // Regla de negocio: si es un nuevo registro, valida que el código de barras no exista previamente.
        if (producto.getId() == null && productoRepository.findByCodigo(producto.getCodigo()).isPresent()) {
            // Lanza una excepción notificando la duplicidad del código.
            throw new IllegalArgumentException("Ya existe un producto registrado con el código: " + producto.getCodigo());
        }
        // Ejecuta el guardado en la base de datos de MySQL Workbench.
        return productoRepository.save(producto);
    }

    // Sobrescribe el método para eliminar un registro según su identificador.
    @Override
    
    // Aplica transacción SQL de escritura para la eliminación.
    @Transactional
    public void eliminar(Long id) {
        // Valida si el registro existe en la base de datos antes de proceder a borrar.
        if (!productoRepository.existsById(id)) {
            // Lanza una excepción si el ID no existe en MySQL.
            throw new RuntimeException("No existe el producto con el ID: " + id);
        }
        // Ejecuta la orden de eliminación sobre la tabla productos en MySQL Workbench.
        productoRepository.deleteById(id);
    }
}