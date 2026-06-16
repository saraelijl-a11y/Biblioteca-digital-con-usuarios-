package service;
import model.Material;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa el usuario de la biblioteca.
 *
 * @author Sara Elizabeth Jacome Lara 
 * @version 1.0.0
 */

public class Usuario {
    
    private String nombre;
    private String idUsuario;
    private String email;
    private String telefono;
    private String dirrecion;
    private int prestamosActivos;
    private int limitePrestamos;
    private boolean sancionado;
    private List<Prestamo> historialPrestamos;
    
    public Usuario(String nombre,String idUsuario,String email,String telefono,String dirrecion,int limitePrestamos){
        this.nombre = nombre;
        this.idUsuario = idUsuario;
        this.email = email;
        this.telefono = telefono;
        this.dirrecion = dirrecion;
        this.limitePrestamos = limitePrestamos;
        this.prestamosActivos = 0;
        this.sancionado = false;
        this.historialPrestamos = new ArrayList<>();
    }
    
    public boolean puedePedirPrestamo(){
        return !sancionado && prestamosActivos < limitePrestamos;
    }
    
    public void agregarPrestamo(Prestamo p){
        historialPrestamos.add(p);
        prestamosActivos++;
    }
    
    public void devolverPrestamo(){
        if (prestamosActivos > 0){
            prestamosActivos--;
        }
    }
    
    public void aplicarSancion(int dias){
        this.sancionado = true;
        System.out.println("Usuario" + nombre + "sancionado por" + dias + "dias");
    }
    
    public void levantarSancion(){
        this.sancionado = false;
        System.out.println("Sancion levantada para" + nombre);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(String idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDirrecion() {
        return dirrecion;
    }

    public void setDirrecion(String dirrecion) {
        this.dirrecion = dirrecion;
    }

    public int getPrestamosActivos() {
        return prestamosActivos;
    }

    public void setPrestamosActivos(int prestamosActivos) {
        this.prestamosActivos = prestamosActivos;
    }

    public int getLimitePrestamos() {
        return limitePrestamos;
    }

    public void setLimitePrestamos(int limitePrestamos) {
        this.limitePrestamos = limitePrestamos;
    }

    public boolean isSancionado() {
        return sancionado;
    }

    public void setSancionado(boolean sancionado) {
        this.sancionado = sancionado;
    }

    public List<Prestamo> getHistorialPrestamos() {
        return historialPrestamos;
    }

    public void setHistorialPrestamos(List<Prestamo> historialPrestamos) {
        this.historialPrestamos = historialPrestamos;
    }
}
// Fin de la clase Usuario
