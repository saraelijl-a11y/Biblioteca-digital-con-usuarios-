package util;
import service.Prestamo;
import service.Usuario;

/**
 * 
 * Clase utilitaria para evitar notificaciones a los usuarios.
 * 
 * @author Sara Elizabeth Jacome Lara
 * @version 1.0.0
 * 
 */

public class Notificador {
    
    private static final String EMAIL_SENDER = "biblioteca@biblioteca.cl";
    private String ultimoEnvio;
    private int totalNotificaciones;
    
    public Notificador(){
        this.ultimoEnvio = "";
        this.totalNotificaciones = 0;
    }
    
    public static void enviarRecordatorio(Prestamo p) {
        System.out.println("\n--- RECORDATORIO DE DEVOLUCIÓN ---");
        System.out.println("Para: " + p.getUsuario().getEmail());
        System.out.println("De: " + EMAIL_SENDER);
        System.out.println("Asunto: Recordatorio de devolución");
        System.out.println("Estimado " + p.getUsuario().getNombre() + ",");
        System.out.println("El material '" + p.getMaterial().getTitulo() +
                           "' debe ser devuelto el " + p.getFechaDevolucionEsperada());
        System.out.println("Gracias por su preferencia.");
    }
    
    public static void enviarNotificacionMulta(Prestamo p) {
        System.out.println("\n--- NOTIFICACIÓN DE MULTA ---");
        System.out.println("Para: " + p.getUsuario().getEmail());
        System.out.println("De: " + EMAIL_SENDER);
        System.out.println("Asunto: Multa por retraso");
        System.out.println("Estimado " + p.getUsuario().getNombre() + ",");
        System.out.println("Su préstamo del material '" + p.getMaterial().getTitulo() +
                           "' tiene una multa de $" + p.calcularMulta());
        System.out.println("Por favor, regularice su situación.");
    }
    
    public static void enviarConfirmacionPrestamo(Prestamo p) {
        System.out.println("\n--- CONFIRMACIÓN DE PRÉSTAMO ---");
        System.out.println("Para: " + p.getUsuario().getEmail());
        System.out.println("De: " + EMAIL_SENDER);
        System.out.println("Asunto: Confirmación de préstamo");
        System.out.println("Estimado " + p.getUsuario().getNombre() + ",");
        System.out.println("Se ha realizado el préstamo de: " + p.getMaterial().getTitulo());
        System.out.println("Fecha de devolución: " + p.getFechaDevolucionEsperada());
    }
    
    public static void enviarConfirmacionDevolucion(Prestamo p) {
        System.out.println("\n--- CONFIRMACIÓN DE DEVOLUCIÓN ---");
        System.out.println("Para: " + p.getUsuario().getEmail());
        System.out.println("De: " + EMAIL_SENDER);
        System.out.println("Asunto: Devolución registrada");
        System.out.println("Estimado " + p.getUsuario().getNombre() + ",");
        System.out.println("Se ha registrado la devolución de: " +
            p.getMaterial().getTitulo());

        if (p.calcularMulta() > 0) {
            System.out.println("Multa aplicada: $" + p.calcularMulta());
        }
    }

    public void registrarEnvio(String destinatario) {
        this.ultimoEnvio = destinatario;
        this.totalNotificaciones++;
    }

    public String getUltimoEnvio() {
        return ultimoEnvio;
    }

    public void setUltimoEnvio(String ultimoEnvio) {
        this.ultimoEnvio = ultimoEnvio;
    }

    public int getTotalNotificaciones() {
        return totalNotificaciones;
    }

    public void setTotalNotificaciones(int totalNotificaciones) {
        this.totalNotificaciones = totalNotificaciones;
    } 
}
// Fin de la clase Notificador 
