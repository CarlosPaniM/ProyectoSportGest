package sportgest.modelo;

/**
 * Representa una instalación deportiva del centro SportGest.
 *
 * @author CarlosPaniM
 */
public class Instalacion {

    // Constante de clase
    public static final double IVA = 0.21;
    // Atributos estáticos
    private static int numeroInstalaciones = 0;
    // Atributos de instancia (en la Fase 2 se mantienen públicos)
    public String nombre;
    public String tipo;
    public double precioHora;
    public boolean disponible;

    /**
     * Constructor por defecto para incrementar el contador al crear cada objeto
     */
    public Instalacion() {
        numeroInstalaciones++;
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
                + nombre + "- Tipo: "
                + tipo + "Precio/hora: "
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
