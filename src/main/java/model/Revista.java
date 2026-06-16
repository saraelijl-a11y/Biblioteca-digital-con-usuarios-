package model;
import enums.TipoMaterial;

/**
 * 
 * Clase que representa una revista.
 * Hereda de Material y sobreescribe los metodos abstractos.
 * 
 * @author Sara Elizabeth Jacome Lara
 * @version 1.0.0
 * 
 */

public class Revista extends Material {
    
    //====================== ATRIBUTOS ======================
    private int numeroEdicion;
    private String mesPublicacion;
    private String periodicidad;
    private String paisOrigen;
    private String tematica;
    private int tirada;
    
    //====================== CONSTRUCTOR ======================
    public Revista(String titulo,String autor,int anioPublicacion,String isbn,int cantidadCopias,String ubicacion,int numeroEdicion,String mesPublicacion,String periodicidad,String paisOrigen,String tematica,int tirada){
        super(titulo,autor,anioPublicacion,isbn,TipoMaterial.PODCAST,cantidadCopias,ubicacion);
        this.numeroEdicion = numeroEdicion;
        this.mesPublicacion = mesPublicacion;
        this.periodicidad = periodicidad;
        this.paisOrigen = paisOrigen;
        this.tematica = tematica;
        this.tirada = tirada;
    }
    
    @Override 
    public int calcularDuracionPrestamo(){
        return 7;
    }
    
    @Override 
    public String getTipoMaterial(){
        return "Revista";
    }
    
    //====================== GETTERS AND SETTERS ======================
    public int getNumeroEdicion() {
        return numeroEdicion;
    }

    public void setNumeroEdicion(int numeroEdicion) {
        this.numeroEdicion = numeroEdicion;
    }

    public String getMesPublicacion() {
        return mesPublicacion;
    }

    public void setMesPublicacion(String mesPublicacion) {
        this.mesPublicacion = mesPublicacion;
    }

    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        this.periodicidad = periodicidad;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    public String getTematica() {
        return tematica;
    }

    public void setTematica(String tematica) {
        this.tematica = tematica;
    }

    public int getTirada() {
        return tirada;
    }

    public void setTirada(int tirada) {
        this.tirada = tirada;
    } 
}
// Fin de la clase Revista