package service;
import model.Material;
import enums.EstadoPrestamo;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Clase que representa un prestamo de material de la biblioteca.
 *
 * @author Sara Elizabeth Jacome Lara 
 * @version 1.0.0
 */

public class Prestamo {
    
    private int idPrestamo;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucionEsperada;
    private LocalDate fechaDevolucionReal;
    private EstadoPrestamo estado;
    private double multa;
    private Material material;
    private Usuario usuario;
    
    public Prestamo(int idPrestamo,Material material,Usuario usuario,int diasPrestamo){
        this.idPrestamo = idPrestamo;
        this.material = material;
        this.usuario = usuario;
        this.fechaPrestamo = LocalDate.now();
        this.fechaDevolucionEsperada = fechaPrestamo.plusDays(diasPrestamo);
        this.estado = EstadoPrestamo.ACTIVO;
        this.multa = 0;
    }
    
    public void registrarDevolucion(){
        this.fechaDevolucionReal = LocalDate.now();
        this.multa = calcularMulta();
        this.estado = EstadoPrestamo.DEVUELTO;
        material.devolverEjemplar();
        usuario.devolverPrestamo();
        
        if(multa > 0){
            System.out.println("Multa aplicada: $" + multa);
        }
    }
    
    public double calcularMulta(){
        if(fechaDevolucionReal == null){
            return 0;
        }
        if(fechaDevolucionReal.isAfter(fechaDevolucionEsperada)){
            long diasRetraso = ChronoUnit.DAYS.between(fechaDevolucionEsperada,
                    fechaDevolucionReal
            );
            return diasRetraso * 200;
        }
        return 0;
    }
    
    public void renovarPrestamo(int diasExtra){
        if (estado == EstadoPrestamo.ACTIVO){
            fechaDevolucionEsperada = fechaDevolucionEsperada.plusDays(diasExtra);
            System.out.println("Prestamo renovado hasta: " + fechaDevolucionEsperada);
        }
    }
    
    public boolean estaVencido(){
        return LocalDate.now().isAfter(fechaDevolucionEsperada)&& estado == EstadoPrestamo.ACTIVO;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public void setIdPrestamo(int idPrestamo) {
        this.idPrestamo = idPrestamo;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public LocalDate getFechaDevolucionEsperada() {
        return fechaDevolucionEsperada;
    }

    public void setFechaDevolucionEsperada(LocalDate fechaDevolucionEsperada) {
        this.fechaDevolucionEsperada = fechaDevolucionEsperada;
    }

    public LocalDate getFechaDevolucionReal() {
        return fechaDevolucionReal;
    }

    public void setFechaDevolucionReal(LocalDate fechaDevolucionReal) {
        this.fechaDevolucionReal = fechaDevolucionReal;
    }

    public EstadoPrestamo getEstado() {
        return estado;
    }

    public void setEstado(EstadoPrestamo estado) {
        this.estado = estado;
    }

    public double getMulta() {
        return multa;
    }

    public void setMulta(double multa) {
        this.multa = multa;
    }

    public Material getMaterial() {
        return material;
    }

    public void setMaterial(Material material) {
        this.material = material;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
// Fin de la clase Prestamo
