package sportgest.modelo;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * REpresenta una reserva realizada sobre la instalación deportiva. Muestra la
 * relación de asociación entre Reserva e Instalacion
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

    //  MÉTODOS GETTER Y SETTER
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public Instalacion getInstalacion() {
        return instalacion;
    }

    public void setInstalacion(Instalacion instalacion) {
        this.instalacion = instalacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    //MÉTODOS DE COMPORTAMIENTO (FASE 5)
    /**
     * Calcula el precio total abonado por la reserva. Reutiliza el método
     * calcularPrecio() de la instalación asignada.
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
        System.out.println(" Instalación: " + nombreInstalacion);
        System.out.println(" Fecha: " + fecha);
        System.out.println(" Horario: " + horaInicio + " a " + getHoraFin() + " (" + duracion + "hs)");
        System.out.println(" Precio Total: " + calcularPrecio() + " euros");
    }
}
