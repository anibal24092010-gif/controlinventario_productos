package com.sena.controldeinventario;

// Importaciones de Spring Boot para la inicialización y auto-configuración de la aplicación
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal que actúa como el punto de entrada (Entry Point) para la aplicación Spring Boot.
 * La anotación @SpringBootApplication habilita la auto-configuración de Spring,
 * el escaneo de componentes (Controllers, Services, Repositories) y la configuración de beans.
 */
@SpringBootApplication
public class ControldeinventarioApplication {

    /**
     * Método principal (main) que arranca la aplicación.
     * Invoca a SpringApplication.run() para inicializar el contexto de Spring,
     * levantar el servidor web embebido (Tomcat) y conectar la base de datos MySQL.
     * 
     * @param args Argumentos de la línea de comandos pasados al iniciar el sistema.
     */
    public static void main(String[] args) {
        SpringApplication.run(ControldeinventarioApplication.class, args);
    }

}