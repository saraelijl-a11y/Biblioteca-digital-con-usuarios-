package model;
import enums.TipoMaterial;

/**
 * 
 * Clase que representa un audiolibro narrado.
 * Hereda de Material y sobrescribe los metodos abstractos.
 * 
 * @author Sara Elizabeth Jacome Lara
 * @version 1.0.0
 * 
 */

public class AudioLibro extends Material {
    
    //====================== ATRIBUTOS ======================
    private String narrador;
    private int duracionMinutos;
    private String formatoAudio;
    private String editorial;
    private int calidadKbps;
    private int numeroCapitulos;
    
    //====================== CONSTRUCTOR ======================
    public AudioLibro(String titulo,String autor,int anioPublicacion,String isbn,int cantidadCopias,String ubicacion,String narrador,int duracionMinutos,String formatoAudio,String editorial,int calidadKbps,int numeroCapitulos) {
        super(titulo,autor,anioPublicacion,isbn,TipoMaterial.AUDIOLIBRO,cantidadCopias,ubicacion);
        this.narrador = narrador;
        this.duracionMinutos = duracionMinutos;
        this.formatoAudio = formatoAudio;
        this.editorial = editorial;
        this.calidadKbps = calidadKbps;
        this.numeroCapitulos = numeroCapitulos;
    }
    
    @Override
    public int calcularDuracionPrestamo(){
        return 14;
    }
    
    @Override
    public String getTipoMaterial(){
        return "AudioLibro";
    }
    
    //====================== GETTERS AND SETTERS ======================
    public String getNarrador() {
        return narrador;
    }

    public void setNarrador(String narrador) {
        this.narrador = narrador;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public String getFormatoAudio() {
        return formatoAudio;
    }

    public void setFormatoAudio(String formatoAudio) {
        this.formatoAudio = formatoAudio;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public int getCalidadKbps() {
        return calidadKbps;
    }

    public void setCalidadKbps(int calidadKbps) {
        this.calidadKbps = calidadKbps;
    }

    public int getNumeroCapitulos() {
        return numeroCapitulos;
    }

    public void setNumeroCapitulos(int numeroCapitulos) {
        this.numeroCapitulos = numeroCapitulos;
    }  
} // Fin de la clase AudioLibro
