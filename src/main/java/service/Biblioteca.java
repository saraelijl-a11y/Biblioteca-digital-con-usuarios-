package service;
import model.Material;
import enums.TipoMaterial;
import enums.EstadoPrestamo;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que representa la biblioteca.
 * Gestiona el catalogo de materiales, usuarios y prestamos.
 *
 * @author Sara Elizabeth Jacome Lara 
 * @version 1.0.0
 */

public class Biblioteca {
    
    private String nombre;
    private String direccion;
    private String telefono;
    private String horarioAtencion;
    private int capacidadMaxima;
    private List<Material> catalogo;
    private List<Usuario> usuarios;
    private List<Prestamo> prestamosHistoricos;
    
    public Biblioteca(String nombre,String direccion,String telefono,String horarioAtencion,int capacidadMaxima){
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.horarioAtencion = horarioAtencion;
        this.capacidadMaxima = capacidadMaxima;
        this.catalogo = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.prestamosHistoricos = new ArrayList<>();
    }
    
    public void agregarMaterial(Material m){
        catalogo.add(m);
        System.out.println("Material agregado: " + m.getTitulo());
    }
    
    public void registrarUsuario(Usuario u){
        usuarios.add(u);
        System.out.println("Usuario registrado: " + u.getNombre());
    }
    
    public Prestamo realizarPrestamo(Usuario usuario, Material material, int dias){
        if (!usuario.puedePedirPrestamo()){
            System.out.println("Usuario no puede pedir mas prestamos");
            return null;
        }
        if (!material.hayDisponibilidad()){
            System.out.println("Material no disponible");
        }
        int duracion = dias > 0 ? dias : material.calcularDuracionPrestamo();
        Prestamo prestamo = new  Prestamo(prestamosHistoricos.size() + 1,
                                          material, usuario, duracion);
        
        if (material.prestarEjemplar()){
            usuario.agregarPrestamo(prestamo);
            prestamosHistoricos.add(prestamo);
            System.out.println("Prestamo realizado: " + material.getTitulo() + "a" + usuario.getNombre());
            return prestamo;
        }
        return null;
    }
    
    public void recibirDevolucion(int idPrestamo) {
        for (Prestamo p : prestamosHistoricos) {
            if (p.getIdPrestamo() == idPrestamo && p.getEstado() == EstadoPrestamo.ACTIVO) {
                p.registrarDevolucion();
                if (p.calcularMulta() > 0) {
                    p.getUsuario().aplicarSancion(3);
                }
                break;
            }
        }
    }

    public List<Material> buscarMaterialPorTitulo(String titulo) {
        List<Material> resultados = new ArrayList<>();
        for (Material m : catalogo) {
            if (m.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultados.add(m);
            }
        }
        return resultados;
    }
    
    public List<Material> buscarMaterialPorTipo(TipoMaterial tipo) {
        List<Material> resultados = new ArrayList<>();
        for (Material m : catalogo) {
            if (m.getTipo() == tipo) {
                resultados.add(m);
            }
        }
        return resultados;
    }

    public Usuario buscarUsuarioLo(String idUsuario) {
        for (Usuario u : usuarios) {
            if (u.getIdUsuario().equals(idUsuario)) {
                return u;
            }
        }
        return null;
    }

    public List<Prestamo> getPrestamosActivos() {
        List<Prestamo> activos = new ArrayList<>();
        for (Prestamo p : prestamosHistoricos) {
            if (p.getEstado() == EstadoPrestamo.ACTIVO) {
                activos.add(p);
            }
        }
        return activos;
    }

    public double calcularIngresosPorMultas() {
        double total = 0;
        for (Prestamo p : prestamosHistoricos) {
             total += p.getMulta();
        }
        return total;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getHorarioAtencion() {
        return horarioAtencion;
    }

    public void setHorarioAtencion(String horarioAtencion) {
        this.horarioAtencion = horarioAtencion;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public List<Material> getCatalogo() {
        return catalogo;
    }

    public void setCatalogo(List<Material> catalogo) {
        this.catalogo = catalogo;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public List<Prestamo> getPrestamosHistoricos() {
        return prestamosHistoricos;
    }

    public void setPrestamosHistoricos(List<Prestamo> prestamosHistoricos) {
        this.prestamosHistoricos = prestamosHistoricos;
    }
}
// Fin de la clase Biblioteca
