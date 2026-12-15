package sportgest.aplicacion;

import java.time.LocalDate;
import java.time.LocalTime;
import sportgest.modelo.Instalacion;
import sportgest.modelo.Reserva;

/**
 * Punto de entrada principal a la aplicación.
 *
 * @author CarlosPaniM
 */
public class Main {

    /**
     * Punto de entrada principal a la aplicación.
     *
     * @param args Argumentos de la línea de comandos.
     */
    public static void main(String[] args) {
        System.out.println("== FASE 6: PRUEBAS DE SOBRECARGA, STRING Y STRINGBUILDER ==");

        // Instanciacion de dos instalaciones deportivas
        Instalacion padel1 = new Instalacion("Pista de Padel 1", "Padel", 12.0);
        Instalacion tenis1 = new Instalacion("Pista de Tenis 1", "Tenis", 15.0);

        // Crear reserva con el CONSTRUCTOR SOBRECARGADO (5 parámetros - hora inicio 09:00 por defecto)
        Reserva reserva1 = new Reserva("RES001", "Carlos Paniagua", padel1,
                LocalDate.of(2026, 12, 20), 2);
        // Crear reserva con el constructor completo (6 parámetros)
        Reserva reserva2 = new Reserva("RES002", "Laura Gomez", tenis1,
                LocalDate.of(2026, 12, 21), LocalTime.of(16, 30), 1);

        // Prueba del informe generado con StringBuilder (generarDescripcion)
        System.out.println("\n Informe generado con StringBuilder (Reserva 1 - Hora por defecto) ");
        System.out.println(reserva1.generarDescripcion());

        System.out.println("\nInforme generado con StringBuilder (Reserva 2) ");
        System.out.println(reserva2.generarDescripcion());

        // Prueba de métodos de la clase String (buscarCliente y getNombreClienteMayusculas)
        System.out.println("\n--- Pruebas de la clase String ---");
        System.out.println("Cliente 1 en mayusculas: " + reserva1.getNombreClienteMayusculas());

        String busqueda1 = "carlos";
        System.out.println("¿Contiene '" + busqueda1 + "' la Reserva 1?: " + reserva1.buscarCliente(busqueda1));

        String busqueda2 = "Pérez";
        System.out.println("¿Contiene '" + busqueda2 + "' la Reserva 1?: " + reserva2.buscarCliente(busqueda2));
    }

}
