package sportgest.aplicacion;

import sportgest.modelo.Instalacion;

/**
 * Clase principal de pruebas para verificar la Fase 2 de SportGest.
 *
 * @author CarlosPaniM
 */
public class Main {

    //FASE 1. Instaciacion de las instalaciones
    /**
     * Punto de entrada principal a la aplicación.
     *
     * @param args Argumentos de la línea de comandos.
     */

    public static void main(String[] args) {

        // primera instanciacion PADEL 
        Instalacion pistaPadel = new Instalacion();
        pistaPadel.nombre = "Pista de Padel 1 ";
        pistaPadel.tipo = "Padel. ";
        pistaPadel.precioHora = 12d;
        pistaPadel.disponible = true;

        //segunda instancia TENIS
        Instalacion pistaTenis = new Instalacion();
        pistaTenis.nombre = "Pista de Tenis 1 ";
        pistaTenis.tipo = "Tenis. ";
        pistaTenis.precioHora = 15d;
        pistaTenis.disponible = true;

        //Tercera Instancia FUTBOL
        Instalacion pistaFutbol = new Instalacion();
        pistaFutbol.nombre = "Pista de Futbol 1 ";
        pistaFutbol.tipo = "Futbol. ";
        pistaFutbol.precioHora = 25d;
        pistaFutbol.disponible = true;
        
        // Prueba del metodo  mostrarInformacion()
        System.out.println("--- Informacion de las instalaciones ---");
        pistaPadel.mostrarInformacion();
        pistaTenis.mostrarInformacion();
        pistaFutbol.mostrarInformacion();
        
        // Prueba del metodo calcularPrecio(int horas)
        System.out.println("\n--- Calculo de precios de alquiler ---");
        int horasReserva = 2;
        double precioTotal = pistaPadel.calcularPrecio(horasReserva);
        System.out.println("Precio de alquilar " + pistaPadel.nombre + " durante "
                + horasReserva + " horas: " + precioTotal + " euros");
        
        // Prueba del método cambiarDisponibilidad(boolean disponible)
        System.out.println("\n--- Modificacion de disponibilidad ---");
        System.out.println("Cambiando disponibilidad de " + pistaTenis.nombre + " a no disponible ");
        pistaTenis.cambiarDisponibilidad(false);
        pistaTenis.mostrarInformacion();
        
        // Prueba del método estático getNumeroInstalaciones() y la constante IVA
        System.out.println("\n--- Datos del centro ---");
        System.out.println("Total de instalaciones creadas: " + Instalacion.getNumeroInstalaciones());
        System.out.println("Porcentaje de IVA aplicado: " + (Instalacion.IVA * 100) + " %");

    }

}
