package model;
import enums.TipoMaterial;

/**
 * 
 * Clase que representa una cancion o album musical.
 * Hereda de Material y sobrescribe los metodos abstractos.
 * 
 * @author Sara Elizabeth Jacome Lara
 * @version 1.0.0
 * 
 */

public class Cancion extends Material {
    
    //====================== ATRIBUTOS ======================
    private int duracionSegundos;
    private String album;
    private String generoMusical;
    private String artista;
    private String discografica;
    private int numeroPista;
    
    //====================== CONSTRUCTOR ======================
    public Cancion(String titulo,String autor,int anioPublicacion,String isbn,int cantidadCopias,String ubicacion,int duracionSegundos,String album,String generoMusical,String artista,String discografia,int numeroPista){
        super(titulo,autor,anioPublicacion,isbn, TipoMaterial.CANCION,cantidadCopias,ubicacion);
        this.duracionSegundos = duracionSegundos;
        this.album = album;
        this.generoMusical = generoMusical;
        this.artista = artista;
        this.discografica = discografica;
        this.numeroPista = numeroPista;
    }
    
    @Override
    public int calcularDuracionPrestamo(){
        return 3;
    }
    
    @Override
    public String getTipoMaterial(){
        return "Cancion";
    }
    
    //====================== GETTERS AND SETTERS ======================
    public int getDuracionSegundos() {
        return duracionSegundos;
    }

    public void setDuracionSegundos(int duracionSegundos) {
        this.duracionSegundos = duracionSegundos;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public String getGeneroMusical() {
        return generoMusical;
    }

    public void setGeneroMusical(String generoMusical) {
        this.generoMusical = generoMusical;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getDiscografica() {
        return discografica;
    }

    public void setDiscografica(String discografica) {
        this.discografica = discografica;
    }

    public int getNumeroPista() {
        return numeroPista;
    }

    public void setNumeroPista(int numeroPista) {
        this.numeroPista = numeroPista;
    } 
} // Fin de la clase Cancion.
