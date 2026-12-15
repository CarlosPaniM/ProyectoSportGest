package sportgest.modelo;

/**
 * Representa una instalación deportiva del centro SportGest.
 * Encapsulamiento implementado en la FASE 3 y constructores sobrecargados en la FASE 4.
 *
 * @author CarlosPaniM
 */
public class Instalacion {

    // Constante de clase
    public static final double IVA = 0.21;
    // Atributos estáticos
    private static int numeroInstalaciones = 0;
    // Atributos de instancia (en la Fase 3 se cambian a privados)
    private String nombre;
    private String tipo;
    private double precioHora;
    private boolean disponible;

    // FASE 4 CONSTRUCTORES
    /**
     * Constructor por defecto para incrementar el contador al crear cada objeto
     */
    private Instalacion() {
        numeroInstalaciones++;
    }
    public Instalacion(String nombre, String tipo, double precioHora) {
        this(nombre, tipo, precioHora, true);
    }
    /** 
     * Constructor completo que recibe todos los atributos.
     * 
     * @param nombre Nombre de la instalación.
     * @param tipo Tipo de deporte.
     * @param precioHora Precio por hora de alquiler.
     * @param disponible Estado de disponibilidad inicial.
     */
    
    public Instalacion(String nombre, String tipo, double precioHora, boolean disponible) {
        this(); // Llama al constructor por defecto para incrementar numeroInstalaciones
        this.nombre = nombre;
        this.tipo = tipo;
        setPrecioHora(precioHora); // Reutiliza la validacion de precio negativo
        this.disponible = disponible;
    }
    /** 
     * Constructor de copia que permite duplicar una instalación a partir de otra.
     * 
     * @param otra Instalación original de la que se copiarán los datos.
     */
    
    public Instalacion(Instalacion otra) {
        this(otra.getNombre(), otra.getTipo(), otra.getPrecioHora(), otra.isDisponible());
    }
    
    // Metodos GETTER y SETTER (FASE 3)
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecioHora() {
        return precioHora;
    }

    public void setPrecioHora(double precioHora) {
        if(precioHora >= 0) {
            this.precioHora = precioHora;
        }else{
            System.out.println("Error: El precio no puede ser negativo (" + precioHora + " €)");
        }
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    /**
     * Devuelve el número total de instalaciones que se han creado.
     *
     * @return Total de objetos Instalacion instanciados.
     */
    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }

    /**
    * Muestra por consola los datos detallados de la instalación. 
    */
    public void mostrarInformacion() {
        System.out.println("Instalacion: "
                + nombre + " - Tipo: "
                + tipo + " Precio/hora: "
                + precioHora + " Disponible: " + disponible);
    }

    /** 
     * Calcula el precio total de alquiler de la instalación según las horas indicadas
     * 
     *@param horas Número de horas de alquiler.
     * @return Importe total del alquiler o 0.0 si las horas son menores o iguales a cero.
     */
    public double calcularPrecio(int horas) {
        if (horas <= 0) {
            return 0.0;
        }
        return precioHora * horas;

    }

    /** 
     * Modifica el estado de disponibilidad de la instalación.
     * 
     * @param disponible Nuevo estado (true para disponible, false para no disponible).
     */
    public void cambiarDisponibilidad(boolean disponible) {
        this.disponible = disponible;
    }

}
