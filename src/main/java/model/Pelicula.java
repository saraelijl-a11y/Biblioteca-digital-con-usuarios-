package model;
import enums.TipoMaterial;

/**
 * 
 * Clase que representa una pelicula.
 * Hereda de Material y sobreescribe los metodos abstractos.
 * 
 * @author Sara Elizabeth Jacome Lara
 * @version 1.0.0
 * 
 */

public class Pelicula extends Material {
    
    //====================== ATRIBUTOS ======================
    private int duracionMinutos;
    private String director;
    private String genero;
    private String clasificacion;
    private String actoresPrincipales;
    private String estudio;
    
    //====================== CONSTRUCTOR ======================
    public Pelicula(String titulo,String autor,int anioPublicacion,String isbn,int cantidadCopias,String ubicacion,int duracionMinutos,String director,String genero,String clasificacion,String actoresPrincipales,String estudio){
        super(titulo,autor,anioPublicacion,isbn,TipoMaterial.PELICULA,cantidadCopias,ubicacion);
        this.duracionMinutos = duracionMinutos;
        this.director = director;
        this.genero = genero;
        this.clasificacion = clasificacion;
        this.actoresPrincipales = actoresPrincipales;
        this.estudio = estudio;
    }
    
    @Override
    public int calcularDuracionPrestamo(){
        return 5;
    }
    
    @Override 
    public String getTipoMaterial(){
        return "Pelicula";
    }
    
    //====================== GETTERS AND SETTERS ======================
    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    public String getActoresPrincipales() {
        return actoresPrincipales;
    }

    public void setActoresPrincipales(String actoresPrincipales) {
        this.actoresPrincipales = actoresPrincipales;
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }
}
// Fin de la clase Pelicula
