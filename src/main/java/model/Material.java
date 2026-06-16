package model;
import enums.TipoMaterial;
import java.time.LocalDate;

/**
 * 
 * Clase abstracta que representa un material generico de la biblioteca.
 * Contiene los atributos y metodos comunes a todos los materiales.
 * 
 * @author Sara Elizabeth Jacome Lara
 * @version 1.0.0
 * 
 */

public abstract class Material {
    
    //====================== ATRIBUTOS ======================
    protected String titulo;
    protected String autor;
    protected int anioPublicacion;
    protected String isbn;
    protected TipoMaterial tipo;
    protected boolean disponible;
    protected int cantidadCopias;
    protected int copiasDisponibles;
    protected LocalDate fechaAdquisicion;
    protected String ubicacion;
    
    //====================== CONSTRUCTOR ======================
    public Material(String titulo,String autor,int anioPublicacion,String isbn,TipoMaterial tipoMaterial, int cantidadCopias,String ubicacion){
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.isbn = isbn;
        this.tipo = tipo;
        this.cantidadCopias = cantidadCopias;
        this.copiasDisponibles = cantidadCopias;
        this.disponible = cantidadCopias > 0;
        this.fechaAdquisicion = LocalDate.now();
        this.ubicacion = ubicacion;
    }
    
    //====================== METODOS ABSTRACTOS ======================
    public abstract int calcularDuracionPrestamo();
    public abstract String getTipoMaterial();
    
    //====================== METODOS CONCRETOS ======================
    public boolean prestarEjemplar(){
        if (copiasDisponibles > 0){
            copiasDisponibles--;
            disponible = copiasDisponibles > 0;
            return true;
        }
        return false;
    }
    
    public void devolverEjemplar(){
        if (copiasDisponibles < cantidadCopias){
            copiasDisponibles++;
            disponible = true;
        }
    }
    
    public boolean hayDisponibilidad(){
        return copiasDisponibles > 0;
    }
    
    //====================== GETTERS AND SETTERS ======================

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public void setAnioPublicacion(int anioPublicacion) {
        this.anioPublicacion = anioPublicacion;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public TipoMaterial getTipo() {
        return tipo;
    }

    public void setTipo(TipoMaterial tipo) {
        this.tipo = tipo;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public int getCantidadCopias() {
        return cantidadCopias;
    }

    public void setCantidadCopias(int cantidadCopias) {
        this.cantidadCopias = cantidadCopias;
    }

    public int getCopiasDisponibles() {
        return copiasDisponibles;
    }

    public void setCopiasDisponibles(int copiasDisponibles) {
        this.copiasDisponibles = copiasDisponibles;
    }

    public LocalDate getFechaAdquisicion() {
        return fechaAdquisicion;
    }

    public void setFechaAdquisicion(LocalDate fechaAdquisicion) {
        this.fechaAdquisicion = fechaAdquisicion;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }  
}
// FIN DE LA CLASE MATERIAL
