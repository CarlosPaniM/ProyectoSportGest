package sportgest.aplicacion;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import sportgest.modelo.Instalacion;
import sportgest.modelo.Reserva;

/**
 * Clase principal para probar las funcionalidades de la Fase 7 Evaluará el
 * manejo de LocalDate, LocalTime, LocalDateTime, formatos e intervalos
 * temporales.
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
        System.out.println("=== FASE 7: PRUEBAS DE GESTION DE FECHAS Y HORAS (java.time) ===");

        // 1. Instanciación de instalaciones deportivas de prueba
        Instalacion padel1 = new Instalacion("Pista de Pádel 1", "Pádel", 12.0); // Pista con tarifa de 12€/hora
        Instalacion tenis1 = new Instalacion("Pista de Tenis 1", "Tenis", 15.0); // Pista con tarifa de 15€/hora

        // 2. Creación de reservas con distintas fechas para probar todas las condiciones
        // Reserva para una fecha futura específica (usando constructor sobrecargado de 5 parámetros. 09:00 por defecto)
        Reserva reservaFutura = new Reserva(
                "RES001",
                "Carlos Paniagua",
                padel1,
                LocalDate.of(2026, 12, 20),// Fecha fija en el futuro
                2 // 2 horas de duración
        );

        // Reserva para el día de HOY (usando LocalDate.now() para que la prueba dinámica siempre funcione)
        Reserva reservaHoy = new Reserva(
                "RES002",
                "Laura Gómez",
                tenis1, LocalDate.now(), // Captura la fecha actual del sistema
                LocalTime.of(16, 30), // Hora explícita 16:30
                1 // 1 hora de duración
        );

        // Reserva para MAÑANA (usando LocalDate.now().plusDays(1))
        Reserva reservaManana = new Reserva(
                "RES003",
                "Pedro Martínez",
                padel1,
                LocalDate.now().plusDays(1), // Calcula automáticamente la fecha de mañana
                LocalTime.of(11, 0), // Hora explícita 11:00
                2 // 2 horas de duración
        );

        // PRUEBA 1: Formatos de fecha (dd/MM/yyyy) y hora (HH:mm)
        System.out.println("\n--- 1. Formateo de Fechas y Horas ---");

        System.out.println("Reserva 1 - Fecha formateada (dd/MM/yyyy): "
                + reservaFutura.getFechaFormateada());// Muestra ej: 20/12/2026

        System.out.println("Reserva 1 - Hora inicio formateada (HH:mm): "
                + reservaFutura.getHoraInicioFormateada()); // Muestra 09:00

        // PRUEBA 2: Cálculo de intervalos (duración en minutos y días restantes)
        System.out.println("\n--- 2. Calculos e Intervalos Temporales ---");
        System.out.println("Reserva 1 - Duracion en minutos: " + reservaFutura.getDuracionMinutos() + " min");// 2 hs * 60 = 120 min
        System.out.println("Reserva 1 - Dias restantes para el partido: " + reservaFutura.getDiasRestantes() + " dias"); // Diferencia con ChronoUnit

        // PRUEBA 3: Combinación en LocalDateTime
        System.out.println("\n--- 3. Objeto LocalDateTime (Fecha + Hora unificadas) ---");
        LocalDateTime fechaHora = reservaFutura.getFechaHoraInicio(); // Une fecha y hora en una sola variable
        System.out.println("Objeto LocalDateTime combinado: " + fechaHora);

        // PRUEBA 4: Comprobación de fecha futura
        System.out.println("\n--- 4. Comprobacion de Fecha Futura ---");
        System.out.println("¿La Reserva 1 es futura?: " + reservaFutura.esFechaFutura()); // Devuelve true/false según isAfter()

        // PRUEBA 5: Clasificación del momento (Hoy, Mañana u Otro día)
        System.out.println("\n--- 5. Clasificacion del Momento de la Reserva ---");
        System.out.println("Reserva Hoy (" + reservaHoy.getCodigo() + "): Momento -> " + reservaHoy.getMomentoReserva()); // Imprime "Hoy"
        System.out.println("Reserva Maniana (" + reservaManana.getCodigo() + "): Momento -> " + reservaManana.getMomentoReserva()); // Imprime "Mañana"
        System.out.println("Reserva Futura (" + reservaFutura.getCodigo() + "): Momento -> " + reservaFutura.getMomentoReserva()); // Imprime "Otro día"

        // PRUEBA 6: Impresión de descripciones formateadas con StringBuilder (Fase 6 + Fase 7)
        System.out.println("\n--- 6. Informes completados con StringBuilder ---");
        System.out.println(reservaHoy.generarDescripcion());

    }

}
