package ni.edu.uam.modelos;

import java.util.Date;

public class Motocicleta extends Vehiculo{
    private int cilindrada;
    private String tipo;

    public Motocicleta(int cilindrada, String tipo) {
        this.cilindrada = cilindrada;
        this.tipo = tipo;
    }

    public Motocicleta(String marca, String modelo, Date anio, double velocidadMaxima, int cilindrada, String tipo) {
        super(marca, modelo, anio, velocidadMaxima);
        this.cilindrada = cilindrada;
        this.tipo = tipo;
    }

    public void mostrarInformacion() {
        System.out.println("Motocicleta: " + getMarca() + " " + getModelo() + " (" + getAnio() + ")");
        System.out.println("Velocidad máxima: " + getVelocidadMaxima() + " km/h");
        System.out.println("Cilindrada: " + cilindrada + " cc, Tipo: " + tipo);
    }



}
