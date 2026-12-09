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
        pistaPadel.disponible = true;
        
        //segunda instancia TENIS
        Instalacion pistaTenis = new Instalacion();
        pistaTenis.nombre = "Pista de Tenis 1 -> ";
        pistaTenis.tipo = "Tenis, ";
        pistaTenis.precioHora = 15d;
        pistaTenis.disponible= true;
        
        //Tercera Instancia FUTBOL
        Instalacion pistaFutbol = new Instalacion();
        pistaFutbol.nombre = "Pista de Futbol 1 -> ";
        pistaFutbol.tipo = "Futbol, ";
        pistaFutbol.precioHora = 25d;
        pistaFutbol.disponible = true;

    }
    
}
