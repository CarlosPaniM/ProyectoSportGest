package sportgest.modelo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * REpresenta una reserva realizada sobre la instalación deportiva. Muestra la
 * Relación de asociación entre Reserva e Instalacion Incorpora sobrecarga de
 * constructores y manipulación de cadenas con String y StringBuilder.
 *
 * @author CarlosPaniM
 */
public class Reserva {

    //atributos privados (encapsulamiento)
    private String codigo;
    private String nombreCliente;
    private Instalacion instalacion; //relacion con la clase Instalacion
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;

    // CONSTRUCTOR COMPLETO (FASE 5)
    /**
     * Constructor con todos los atributos.
     *
     * @param codigo Identificador de la reserva (ej: "RES001").
     * @param nombreCliente Nombre del usuario que reserva.
     * @param instalacion Instalación deportiva reservada.
     * @param fecha Día de la reserva (LocalDate).
     * @param horaInicio Hora de comienzo (LocalTime).
     * @param duracion Duración en horas.
     */
    public Reserva(String codigo, String nombreCliente, Instalacion instalacion,
            LocalDate fecha, LocalTime horaInicio, int duracion) {

        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion;
    }

    // CONSTRUCTOR SOBRECARGADO (FASE 6)
    /**
     * Constructor sobrecargado que asigna las 09:00 como hora de inicio por
     * defecto.
     *
     * @param codigo Identificador de la reserva.
     * @param nombreCliente Nombre del usuario.
     * @param instalacion Instalación reservada.
     * @param fecha Día de la reserva.
     * @param duracion Duración en horas.
     */
    public Reserva(String codigo, String nombreCliente, Instalacion instalacion,
            LocalDate fecha, int duracion) {
        // Llama al constructor principal de 6 parametros fijando la hora a las 09:00
        this(codigo, nombreCliente, instalacion, fecha, LocalTime.of(9, 0), duracion);
    }

    //  MÉTODOS GETTER Y SETTER
    /**
     * Obtiene el código de la reserva.
     *
     * @return Identificador de la reserva.
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Modifica el código de la reserva.
     *
     * @param codigo Nuevo código.
     */
    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    /**
     * Obtiene el nombre del cliente.
     *
     * @return Nombre del cliente.
     */
    public String getNombreCliente() {
        return nombreCliente;
    }

    /**
     * Modifica el nombre del cliente.
     *
     * @param nombreCliente Nuevo nombre.
     */
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    /**
     * Obtiene la instalación asignada.
     *
     * @return Objeto Instalacion.
     */
    public Instalacion getInstalacion() {
        return instalacion;
    }

    /**
     * Asigna una instalación deportiva a la reserva.
     *
     * @param instalacion Objeto Instalacion.
     */
    public void setInstalacion(Instalacion instalacion) {
        this.instalacion = instalacion;
    }

    /**
     * Obtiene la fecha de la reserva.
     *
     * @return Objeto LocalDate.
     */
    public LocalDate getFecha() {
        return fecha;
    }

    /**
     * Establece la fecha de la reserva.
     *
     * @param fecha Objeto LocalDate.
     */
    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    /**
     * Obtiene la hora de inicio.
     *
     * @return Objeto LocalTime.
     */
    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    /**
     * Establece la hora de inicio.
     *
     * @param horaInicio Objeto LocalTime.
     */
    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    /**
     * Obtiene la duración en horas.
     *
     * @return Número de horas.
     */
    public int getDuracion() {
        return duracion;
    }

    /**
     * Modifica la duración de la reserva.
     *
     * @param duracion Horas contratadas.
     */
    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    //MÉTODOS DE COMPORTAMIENTO (FASE 5)
    /**
     * Devuelve el total en euros (€). Delega en
     * instalacion.calcularPrecio(duracion). Comprueba (instalacion != null)
     * para evitar NullPointerException.
     *
     * @return Importe total en euros.
     */
    public double calcularPrecio() {
        if (instalacion != null) { //Tenemos una pista asignada a esta reserva?
            return instalacion.calcularPrecio(duracion);// Le pedimos a la instalacion que calcule el precio para las horas de esta reserva
        }
        return 0.0; //Si NO hay instalación (null):Salta directamente al return, protegiendo la ejecución para que el programa siga funcionando con total seguridad.
    }

    /**
     * Calcula la hora final sumando las horas de duración a la hora de inicio.
     *
     * @return Objeto LocalTime con la hora final.
     */
    public LocalTime getHoraFin() {
        if (horaInicio != null) { //si la hora de inicio NO es null y si la reserva tiene una hora de inicio asignada
            return horaInicio.plusHours(duracion);// suma la duracion a la hora de inicio
        }
        return null; //Si no habia hora de inicio asignada el metodo devuelve null porque es imposible calcular a que hora termina algo que no ha empezado.
    }

    /**
     * Muestra por consola el desglose completo de la reserva
     */
    public void mostrarInformacion() {
        String nombreInstalacion = (instalacion != null) ? instalacion.getNombre() : "Sin asignar";
        //si la reserva tiene una pista asignada, pone su nombre, y si no tiene ninguna, pone 'Sin asignar'.
        System.out.println("Reserva [" + codigo + "]");
        System.out.println(" Cliente: " + nombreCliente);
        System.out.println(" Instalacion: " + nombreInstalacion);
        System.out.println(" Fecha: " + fecha);
        System.out.println(" Horario: " + horaInicio + " a " + getHoraFin() + " (" + duracion + "hs)");
        System.out.println(" Precio Total: " + calcularPrecio() + " euros");
    }

    //  METODOS DE CADENAS Y STRINGBUILDER (FASE 6)
    /**
     * Comprueba si el nombre del cliente contiene el texto indicado (sin
     * importar mayúsculas/minúsculas).
     *
     * @param texto Texto a buscar en el nombre.
     * @return true si coincide o contiene el texto, false en caso contrario.
     */
    public boolean buscarCliente(String texto) {
        if (nombreCliente != null && texto != null) {
            return nombreCliente.toLowerCase().contains(texto.toLowerCase());
        }
        return false;
    }

    /**
     * Devuelve el nombre del cliente transformado en mayúsculas.
     *
     * @return Nombre del cliente en mayúsculas.
     */
    public String getNombreClienteMayusculas() {
        if (nombreCliente != null) {
            return nombreCliente.toUpperCase();
        }
        return "";
    }

    /**
     * Construye un informe formateado de la reserva utilizando la clase
     * StringBuilder.
     *
     * @return Cadena de texto con el informe completo de la reserva.
     */
    public String generarDescripcion() {
        StringBuilder sb = new StringBuilder();// Instancia StringBuilder para concatenar texto de forma óptima

        String nombreInst = (instalacion != null) ? instalacion.getNombre() : "Sin asignar";
        String tipoInst = (instalacion != null) ? " (" + instalacion.getTipo() + ")" : "";

        sb.append("RESERVA ").append(codigo).append("\n"); // append() añade fragmentos de texto al búfer
        sb.append("Cliente: ").append(nombreCliente).append("\n");
        sb.append("Instalacion: ").append(nombreInst).append(tipoInst).append("\n");
        sb.append("Fecha: ").append(fecha).append("\n");
        sb.append("Horario: ").append(horaInicio).append(" - ").append(getHoraFin()).append("\n");
        sb.append("Precio: ").append(calcularPrecio()).append(" euros");

        return sb.toString(); // Convierte todo el contenido construido a un String estándar
    }

    // --- (FASE 7)MÉTODOS DE GESTIÓN DE FECHAS Y HORAS  ---
    /**
     * Devuelve la fecha con formato dd/MM/yyyy.
     *
     * @return Cadena con la fecha formateada.
     */
    public String getFechaFormateada() {
        if (fecha != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy"); // Define la plantilla del formato (día/mes/año)
            return fecha.format(formatter);// Aplica el formateador al objeto LocalDate
        }
        return "";
    }

    /**
     * Devuelve la hora de inicio con el formato HH:mm.
     *
     */
    public String getHoraInicioFormateada() {
        if (horaInicio != null) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm");
            return horaInicio.format(formatter);
        }
        return "";
    }

    /**
     * Comprueba si la fecha de la reserva es posterior al día de hoy (fecha
     * futura).
     *
     * @return true si la reserva es futura, false en caso contrario.
     */
    public boolean esFechaFutura() {
        if (fecha != null) {
            return fecha.isAfter(LocalDate.now()); // isAfter() compara la fecha con el momento actual obtenido con LocalDate.now()
        }
        return false;
    }

    /**
     * Calcula cuántos días faltan desde la fecha actual hasta el día de la
     * reserva.
     *
     * @return Número de días de diferencia (positivo si es futura, negativo si
     * ya pasó).
     */
    public long getDiasRestantes() {
        if (fecha != null) {
            return ChronoUnit.DAYS.between(LocalDate.now(), fecha); // ChronoUnit.DAYS.between() calcula los días entre dos fechas
        }
        return 0;
    }

    /**
     * Calcula la duración total de la reserva expresada en minutos.
     *
     * @return Duración convertida a minutos.
     */
    public int getDuracionMinutos() {
        return duracion * 60; // Convierte las horas a minutos multiplicando por 60
    }

    /**
     * Genera y devuelve un objeto LocalDateTime que combina la fecha y la hora
     * de inicio.
     *
     * @return Objeto LocalDateTime correspondiente a la fecha y hora de inicio
     * de la reserva.
     */
    public LocalDateTime getFechaHoraInicio() {
        if (fecha != null && horaInicio != null) {
            return LocalDateTime.of(fecha, horaInicio); // LocalDateTime.of() une un LocalDate y un LocalTime en un solo timestamp
        }
        return null;
    }

    /**
     * Clasifica el día de la reserva indicando si es para "Hoy", "Mañana" u
     * "Otro día".
     *
     * @return Cadena "Hoy", "Mañana" u "Otro día".
     */
    public String getMomentoReserva() {
        if (fecha == null) {
            return "Sin fecha";
        }
        LocalDate hoy = LocalDate.now(); // Obtiene el día actual del sistema
        if (fecha.isEqual(hoy)) { // isEqual() comprueba si las dos fechas coinciden exactamente
            return "Hoy";
        } else if (fecha.isEqual(hoy.plusDays(1))) { // plusDays(1) calcula la fecha correspondiente al día de mañana
            return "Maniana";
        } else {
            return "Otro dia";
        }
    }
}
