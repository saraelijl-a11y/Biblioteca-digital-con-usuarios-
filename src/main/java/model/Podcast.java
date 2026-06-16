package model;
import enums.TipoMaterial;

/**
 * 
 * Clase que representa un episodio de podcast.
 * Hereda de Material y sobreescribe los metodos abstractos.
 * 
 * @author Sara Elizabeth Jacome Lara
 * @version 1.0.0
 * 
 */

public class Podcast extends Material {
    
    //====================== ATRIBUTOS ======================
    private int numeroEpisodio;
    private String temporada;
    private int duracionMinutos;
    private String anfitrion;
    private String plataforma;
    private String tema;
    
    //====================== CONSTRUCTOR ======================
    public Podcast(String titulo,String autor,int anioPublicacion,String isbn,int cantidadCopias,String ubicacion,int numeroEpisodio,String temporada,int duracionMinutos,String anfitrion,String plataforma,String tema){
        super(titulo,autor,anioPublicacion,isbn,TipoMaterial.PODCAST,cantidadCopias,ubicacion);
        this.numeroEpisodio = numeroEpisodio;
        this.temporada = temporada;
        this.duracionMinutos = duracionMinutos;
        this.anfitrion = anfitrion;
        this.plataforma = plataforma;
        this.tema = tema; 
    }
    
    @Override 
    public int calcularDuracionPrestamo(){
        return 5;
    }
    
    @Override 
    public String getTipoMaterial(){
        return "Podcast";
    }
    
    //====================== GETTERS AND SETTERS ======================

    public int getNumeroEpisodio() {
        return numeroEpisodio;
    }

    public void setNumeroEpisodio(int numeroEpisodio) {
        this.numeroEpisodio = numeroEpisodio;
    }

    public String getTemporada() {
        return temporada;
    }

    public void setTemporada(String temporada) {
        this.temporada = temporada;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public String getAnfitrion() {
        return anfitrion;
    }

    public void setAnfitrion(String anfitrion) {
        this.anfitrion = anfitrion;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    } 
}
// Fin de la clase Podcast
