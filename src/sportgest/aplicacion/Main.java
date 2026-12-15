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
        System.out.println("== FASE 5: PRUEBAS DE LA CLASE RESERVA ==");

        // Instanciacion de dos instalaciones deportivas
        Instalacion padel1 = new Instalacion("Pista de Padel 1", "Padel", 12.0);
        Instalacion tenis1 = new Instalacion("Pista de Tenis 1", "Tenis", 15.0);

        //. Crear dos reservas asociadas a instalaciones diferentes
        Reserva reserva1 = new Reserva("RES001", "Carlos Paniagua", padel1,
                LocalDate.of(2026, 12, 20), LocalTime.of(10, 0), 2);
        Reserva reserva2 = new Reserva("RES002", "Laura Gomez", tenis1,
                LocalDate.of(2026, 12, 21), LocalTime.of(16, 30), 1);

        //  Mostrar la información completa de ambas reservas
        System.out.println("\n--- Reserva 1 ---");
        reserva1.mostrarInformacion();
        System.out.println("\n--- Reserva 2 ---");
        reserva2.mostrarInformacion();

    }

}
