package sportgest.aplicacion;

import sportgest.modelo.Instalacion;

/**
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
        System.out.println("=== FASE 4: CONSTRUCTORES Y CONSTRUCTOR DE COPIA ===");
        
        // 1. Instanciación con el constructor de 3 parámetros (disponible = true por defecto)
        Instalacion padel1 = new Instalacion("Pista 1", "Padel", 12.0);
        // 2. Instanciación con el constructor completo de 4 parámetros
        Instalacion tenis1 = new Instalacion("Pista de Tenis 1", "Tenis", 15.0, true);
        // 3. Instanciación mediante el CONSTRUCTOR DE COPIA
        Instalacion padel2 = new Instalacion(padel1);
        
        // 4. Mostrar estado inicial (Original vs Copia)
        System.out.println("\n--- Datos iniciales (Original vs Copia) ---");
        System.out.print("padel1 (Original): ");
        padel1.mostrarInformacion();
        
        System.out.print("padel2 (Copia): ");
        padel2.mostrarInformacion();
        
        // 5. COMPROBACION DE INDEPENDENCIA EN MEMORIA
        System.out.println("\n--- Modificando solo la copia (padel2) ---");
        padel2.setNombre("Pista 1 Renombrada");
        padel2.setPrecioHora(18.0);
        padel2.setPrecioHora(18.0);
        
        System.out.println("Verificando que padel1 NO se ha visto afectada:");
        System.out.print("padel1 (Original intacta): ");
        padel1.mostrarInformacion();
        System.out.print("padel2 (Copia modificada): ");
        padel2.mostrarInformacion();
        
        // Prueba del método estático getNumeroInstalaciones() y la constante IVA
        System.out.println("\n--- Datos del centro ---");
        System.out.println("Total de instalaciones creadas: " + Instalacion.getNumeroInstalaciones());
        System.out.println("Porcentaje de IVA aplicado: " + (Instalacion.IVA * 100) + " %");

    }

}
