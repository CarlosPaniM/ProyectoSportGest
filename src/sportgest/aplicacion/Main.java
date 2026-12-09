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

        // Instanciación y asignación mediante SETTERS (Fase 3)
        Instalacion pistaPadel = new Instalacion();
        pistaPadel.setNombre("Pista de Padel 1");
        pistaPadel.setTipo("Padel");
        pistaPadel.setPrecioHora(12.0);
        pistaPadel.setDisponible(true);

        //segunda instancia TENIS
        Instalacion pistaTenis = new Instalacion();
        pistaTenis.setNombre("Pista de Tenis 1");
        pistaTenis.setTipo("Tenis");
        pistaTenis.setPrecioHora(15.0);
        pistaTenis.setDisponible(true);

        //Tercera Instancia FUTBOL
        Instalacion pistaFutbol = new Instalacion();
        pistaFutbol.setNombre("Pista de Futbol 1");
        pistaFutbol.setTipo("Futbol");
        pistaFutbol.setPrecioHora(25.0);
        pistaFutbol.setDisponible(true);

        // Prueba del metodo  mostrarInformacion()
        System.out.println("--- Informacion de las instalaciones ---");
        pistaPadel.mostrarInformacion();
        pistaTenis.mostrarInformacion();
        pistaFutbol.mostrarInformacion();

        // Prueba del metodo calcularPrecio(int horas) En la FASE 3 con el GET
        System.out.println("\n--- Calculo de precios de alquiler ---");
        int horasReserva = 2;
        double precioTotal = pistaPadel.calcularPrecio(horasReserva);
        System.out.println("Precio de alquilar " + pistaPadel.getNombre() + " durante "
                + horasReserva + " horas: " + precioTotal + " euros");

        // Prueba del método cambiarDisponibilidad. Con getNombre() en la FASE 3
        System.out.println("\n--- Modificacion de disponibilidad ---");
        System.out.println("Cambiando disponibilidad de " + pistaTenis.getNombre() + " a no disponible ");
        pistaTenis.cambiarDisponibilidad(false);
        pistaTenis.mostrarInformacion();
        
        //validacion del precio negativo
        System.out.println("\n---VALIDACION DE PRECIO NEGATIVO ---");
        System.out.println("Precio actual de " + pistaPadel.getNombre() + ": " + pistaPadel.getPrecioHora() + " euros");
        System.out.println("Intentando asignar precio de -15.0 euros..");
        pistaPadel.setPrecioHora(-15.0); // Imprime el error por consola y mantiene los 12.0 €
        System.out.println("Precio tras el intento: " + pistaPadel.getPrecioHora() + " euros");
        

        // Prueba del método estático getNumeroInstalaciones() y la constante IVA
        System.out.println("\n--- Datos del centro ---");
        System.out.println("Total de instalaciones creadas: " + Instalacion.getNumeroInstalaciones());
        System.out.println("Porcentaje de IVA aplicado: " + (Instalacion.IVA * 100) + " %");

    }

}
