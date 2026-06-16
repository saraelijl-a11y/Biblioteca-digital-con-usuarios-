package model;
import enums.TipoMaterial;
import enums.CategoriaLibro;

/**
 * 
 * Clase que representa un libro.
 * Hereda de Material y sobrescribe los metodos abstractos.
 * 
 * @author Sara Elizabeth Jacome Lara
 * @version 1.0.0
 * 
 */

public class Libro extends Material {

    //====================== ATRIBUTOS ======================
    private int numeroPaginas;
    private String editorial;
    private String idioma;
    private int edicion;
    private CategoriaLibro categoria;
    private String formato;
    
    //====================== CONSTRUCTOR ======================
    public Libro(String titulo,String autor,int anioPublicacion,String isbn,int cantidadCopias,String ubicacion,int numeroPaginas,String editorial,String idioma,int edicion,CategoriaLibro categoria,String formato){
        super(titulo,autor,anioPublicacion,isbn, TipoMaterial.LIBRO,cantidadCopias,ubicacion);
        this.numeroPaginas = numeroPaginas;
        this.editorial = editorial;
        this.idioma = idioma;
        this.edicion = edicion;
        this.categoria = categoria;
        this.formato = formato;
    }

    @Override
    public int calcularDuracionPrestamo(){
        return 14;
    }
    
    @Override
    public String getTipoMaterial(){
        return "Libro";
    }

    //====================== GETTERS AND SETTERS ======================
    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public int getEdicion() {
        return edicion;
    }

    public void setEdicion(int edicion) {
        this.edicion = edicion;
    }

    public CategoriaLibro getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaLibro categoria) {
        this.categoria = categoria;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }
}
// fin de la clase









