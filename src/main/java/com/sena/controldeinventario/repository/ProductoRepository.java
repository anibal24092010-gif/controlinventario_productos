// Define el paquete del repositorio dentro de la arquitectura del proyecto.
package com.sena.controldeinventario.repository;

// Importa la entidad Producto sobre la que trabajará este repositorio.
import com.sena.controldeinventario.model.Producto;

// Importa la interfaz base JpaRepository de Spring Data para operar sobre la base de datos.
import org.springframework.data.jpa.repository.JpaRepository;

// Importa la anotación Query para construir consultas personalizadas en lenguaje JPQL.
import org.springframework.data.jpa.repository.Query;

// Importa la anotación Repository de Spring.
import org.springframework.stereotype.Repository;

// Importa la estructura de listas de Java.
import java.util.List;

// Importa la clase Optional para prevenir errores de puntero nulo al consultar un registro.
import java.util.Optional;

// Marca esta interfaz como un componente de acceso a datos en el contenedor de Spring.
@Repository

// Extiende JpaRepository indicando que manejará la entidad Producto y su ID es de tipo Long.
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Declara un método de consulta automática que busca un producto por su código de barras.
    Optional<Producto> findByCodigo(String codigo);

    // Escribe una sentencia personalizada JPQL para seleccionar productos con stock crítico (menor o igual a 5).
    @Query("SELECT p FROM Producto p WHERE p.stock <= 5")
    
    // Declara la firma del método que devolverá la lista de productos con bajo inventario.
    List<Producto> findProductosStockBajo();
}