package sportgest.aplicacion;

import sportgest.modelo.Instalacion;


public class Main {
    //FASE 1. Instaciacion de las instalaciones
    public static void main(String[] args) {
        
        // primera instanciacion PADEL 
        Instalacion pistaPadel = new Instalacion();
        pistaPadel.nombre = "Pista de Padel 1 -> ";
        pistaPadel.tipo = "Padel, ";
        pistaPadel.precioHora = 12d;
        pistaPadel.disponibilidad = true;
        
        //segunda instancia TENIS
        Instalacion pistaTenis = new Instalacion();
        pistaTenis.nombre = "Pista de Tenis 1 -> ";
        pistaTenis.tipo = "Tenis, ";
        pistaTenis.precioHora = 15d;
        pistaTenis.disponibilidad = true;
        
        //Tercera Instancia FUTBOL
        Instalacion pistaFutbol = new Instalacion();
        pistaFutbol.nombre = "Pista de Futbol 1 -> ";
        pistaFutbol.tipo = "Futbol, ";
        pistaFutbol.precioHora = 25d;
        pistaFutbol.disponibilidad = true;
        
        //mostrar los datos de las tres instalciones
        System.out.println("INSTALACION 1 : " + pistaPadel.nombre
                + "Tipo: " + pistaPadel.tipo
                + "Precio/Hora: " + pistaPadel.precioHora + " Euros"
                + " Disponible: " + pistaPadel.disponibilidad);
        System.out.println("INSTALACION 2 : " + pistaTenis.nombre
                + "Tipo: " + pistaTenis.tipo
                + "Precio/Hora: " + pistaTenis.precioHora + " euros"
                + " Disponible: " + pistaTenis.disponibilidad);
        System.out.println("INSTALACION 3 : " + pistaFutbol.nombre
                + "Tipo: " + pistaFutbol.tipo
                + "Precio/Hora: " + pistaFutbol.precioHora + " euros"
                + " Disponible: " + pistaFutbol.disponibilidad);
        
    }
    
}
