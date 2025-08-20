package modelo;

/**
 * Clase que representa a un proveedor de servicios.
 * Este será el objeto que guardaremos en el Árbol B.
 */
public class Proveedor {
    
    private int id;                // Identificador único del proveedor
    private String nombre;         // Nombre del trabajador
    private String servicio;       // Tipo de servicio (oficio)
    private double calificacion;   // Calificación de 1 a 5 estrellas (puede ser decimal)

    /**
     * Constructor para inicializar un proveedor con todos sus datos.
     * 
     * @param id           Clave única del proveedor
     * @param nombre       Nombre del trabajador
     * @param servicio     Tipo de servicio (oficio)
     * @param calificacion Calificación de 1 a 5 (puede tener decimales)
     */
    public Proveedor(int id, String nombre, String servicio, double calificacion) {
        this.id = id;
        this.nombre = nombre;
        this.servicio = servicio;
        this.calificacion = calificacion;
    }

    // ==========================
    // Getters y Setters
    // ==========================

    public int getId() {
        return id;
    }

    public void setId(int id) { 
        this.id = id;
    }

    public String getNombre() { 
        return nombre;
    }

    public void setNombre(String nombre) { 
        this.nombre = nombre;
    }

    public String getServicio() { 
        return servicio;
    }

    public void setServicio(String servicio) { 
        this.servicio = servicio;
    }

    public double getCalificacion() { 
        return calificacion;
    }

    public void setCalificacion(double calificacion) { 
        this.calificacion = calificacion;
    }

    /**
     * Método que devuelve la información del proveedor como un String.
     * Muy útil para imprimir resultados en consola.
     */
    @Override
    public String toString() {
    return "Proveedor [ID=" + id + ", Nombre=" + nombre + ", Servicio=" + servicio + ", Calificación=" + calificacion + "]";}
}
