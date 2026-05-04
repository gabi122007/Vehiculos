package ni.edu.uam.modelos;

import java.util.Date;

public class Camion extends Vehiculo {
    private int capacidadCarga;
    private int numeroEjes;

    public Camion(int capacidadCarga, int numeroEjes) {
        this.capacidadCarga = capacidadCarga;
        this.numeroEjes = numeroEjes;
    }

    public Camion(String marca, String modelo, Date anio, double velocidadMaxima, int capacidadCarga, int numeroEjes) {
        super(marca, modelo, anio, velocidadMaxima);
        this.capacidadCarga = capacidadCarga;
        this.numeroEjes = numeroEjes;
    }

    public void mostrarInformacion() {
        System.out.println("Camión: " + getMarca() + " " + getModelo() + " (" + getAnio() + ")");
        System.out.println("Velocidad máxima: " + getVelocidadMaxima() + " km/h");
        System.out.println("Capacidad de carga: " + capacidadCarga + " kg, Ejes: " + numeroEjes);
    }
}
