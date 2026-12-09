package sportgest.modelo;


public class Instalacion {
    
    public static final double IVA = 0.21;
    private static int numeroInstalaciones = 0;
    
    public String nombre;
    public String tipo;
    public double precioHora;
    public boolean disponible;
    
    
    // Constructor por defecto para incrementar el contador al crear cada objeto
    public Instalacion() {
        numeroInstalaciones++;
    }
    
    // Método estático para consultar cuántas instalaciones se han creado
    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }
    // Muestra todos los datos de la instalación
    public void mostrarInformacion() {
        System.out.println("Instalacion: " 
                + nombre + "- Tipo: " 
                + tipo + "Precio/hora: " 
                + precioHora + "Disponible: " + disponible);
    }
    
    // Devuelve el precio de alquilar la instalación durante 'horas'
    public double calcularPrecio(int horas) {
        if(horas <= 0) {
            return 0.0;
        }
        return precioHora * horas;
        
    }
    // Modifica la disponibilidad de la instalación
    public void cambiarDisponibilidad (boolean disponible) {
        this.disponible = disponible;
    }
   
   
 
}
