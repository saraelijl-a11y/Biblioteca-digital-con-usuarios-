package principal;
import model.*;
import service.*;
import util.*;
import enums.*;
import java.time.LocalDate;
import java.util.List;

/**
 * Clase principal del Sistema de Biblioteca Digital. 
 * Demuestra el uso de herencia y polimorfismo con diferentes tipos de materiales.
 * 
 * @author Sara Elizabeth Jacome Lara
 * @version 1.0.0
 */

public class Main {
    
    public static void main(String[]args){
        System.out.println("=".repeat(60));
        System.out.println("BIBLIOTECA DIGITAL - DEMOSTRACION");
        System.out.println("=".repeat(60));
        
        // ========== CREAR BIBLIOTECA ==========
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central",
                "Av. Libros 123", "+56212345678", "Lun-Vie 09:00-20:00", 100);
        
        // ========== CREAR MATERIALES ==========
        Material libro = new Libro("Cien años de soledad", "Gabriel Garcia Marquez",
                1967, "978-84-376-0494-7",5,"Estante A1", 496,
                "R.A.E", "Español", 1, CategoriaLibro.NOVELA, "Fisico");
        
        Material revista = new Revista("National Geographic", "Varios", 2024,
            "NG-2024-01", 3, "Estante B2", 501, "Enero",
            "Mensual", "USA", "Ciencia", 50000);
        
        Material pelicula = new Pelicula("Inception", "Chistopher Nolan", 2010,
            "978-84-376-0494-7", 2, "Estante C3", 148,
            "Chistopher Nolan", "Ciencia Ficcion", "PG-13",
            "Leonardo DiCaprio", "Warner");
        
        biblioteca.agregarMaterial(libro);
        biblioteca.agregarMaterial(revista);
        biblioteca.agregarMaterial(pelicula);
        
        // ========== REGISTRAR USUARIOS ==========
        Usuario usuario = new Usuario("Ana Garcia", "U001",
            "ana@mail.com", "+56912345678", "Calle Falsa 123", 3);
        biblioteca.registrarUsuario(usuario);
        
        // ========== REALIZAR PRESTAMO ==========
        Prestamo prestamo = biblioteca.realizarPrestamo(usuario, libro, 0);
        
        if (prestamo !=null){
            Notificador.enviarConfirmacionPrestamo(prestamo);
        }
        
        // ========== MOSTRAR PRESTAMOS ACTIVOS ==========
        System.out.println("\n Prestamos activos: " +
                biblioteca.getPrestamosActivos().size());
        System.out.println("\n" + "=".repeat(60));
        System.out.println("DEMOSTRACION COMPLETADA");
        System.out.println("=".repeat(60));
    }
}
// Fin de la clase Main 
