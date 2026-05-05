package ni.edu.uam;

import ni.edu.uam.modelos.Auto;
import ni.edu.uam.modelos.Camion;
import ni.edu.uam.modelos.Motocicleta;


public class Main {
    public static void main(String[] args) {

        Motocicleta motocicleta = new Motocicleta("Yamaha", "R3", 2021, 200, 321, "Deportiva");
        Auto auto = new Auto("Toyota", "Corolla", 2022, 180, 4, "Gasolina");
        Camion camion = new Camion("Volvo", "FH", 2020, 120, 20000, 4);

        auto.encender("Auto");
        auto.apagar("Auto");
        auto.mostrarInformacionAuto();

        System.out.println("------------------\n");

        motocicleta.encender("Motocicleta");
        motocicleta.apagar("motocicleta");
        motocicleta.mostrarInformacionMoto();

        System.out.println("------------------\n");

        camion.encender("Camion");
        camion.apagar("Camion");
        camion.mostrarInformacionCamion();


    }
}