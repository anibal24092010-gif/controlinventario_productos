// Define el paquete donde habita el controlador REST.
package com.sena.controldeinventario.controller;

// Importa la entidad Producto desde la capa model.
import com.sena.controldeinventario.model.Producto;

// Importa la interfaz del servicio de productos.
import com.sena.controldeinventario.service.ProductoService;

// Importa Valid para ejecutar las reglas de validación definidas en el modelo.
import jakarta.validation.Valid;

// Importa Autowired para la inyección de dependencias de Spring.
import org.springframework.beans.factory.annotation.Autowired;

// Importa los estados de respuesta HTTP.
import org.springframework.http.HttpStatus;

// Importa ResponseEntity para estructurar respuestas HTTP avanzadas.
import org.springframework.http.ResponseEntity;

// Importa las anotaciones de mapeo de rutas web HTTP.
import org.springframework.web.bind.annotation.*;

// Importa la clase List de Java.
import java.util.List;

// Marca la clase como un Controlador REST que retornará respuestas en formato JSON.
@RestController

// Establece la ruta URL base para acceder a los endpoints de este controlador.
@RequestMapping("/api/productos")

// Permite peticiones de origen cruzado (CORS) desde clientes web o móviles.
@CrossOrigin(origins = "*")
public class ProductoController {

    // Inyecta la capa de servicio para procesar las peticiones.
    @Autowired
    private ProductoService productoService;

    // Mapea las peticiones HTTP GET en la URL /api/productos.
    @GetMapping
    public ResponseEntity<List<Producto>> listar() {
        // Retorna la lista de productos acompañada del código HTTP 200 OK.
        return ResponseEntity.ok(productoService.listarTodos());
    }

    // Mapea las peticiones HTTP POST en la URL /api/productos para registrar productos.
    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody Producto producto) {
        // Inicia bloque try para captura de errores durante el proceso de guardado.
        try {
            // Invoca la capa de servicio para procesar y guardar el producto.
            Producto nuevo = productoService.guardar(producto);
            // Devuelve el producto registrado acompañado del estado HTTP 201 CREATED.
            return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
        // Captura errores como duplicidad de códigos de barras.
        } catch (IllegalArgumentException e) {
            // Devuelve el mensaje de error junto al estado HTTP 400 BAD REQUEST.
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Mapea las peticiones HTTP DELETE en la URL /api/productos/{id} para eliminar productos.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        // Inicia bloque try para controlar la eliminación.
        try {
            // Elimina el producto de la base de datos MySQL Workbench.
            productoService.eliminar(id);
            // Retorna una respuesta sin contenido con estado HTTP 204 NO CONTENT.
            return ResponseEntity.noContent().build();
        // Captura si el ID no existe en MySQL.
        } catch (RuntimeException e) {
            // Retorna el estado HTTP 404 NOT FOUND.
            return ResponseEntity.notFound().build();
        }
    }
}