package ni.edu.uam.modelos;

import java.util.Date;

public class Vehiculo {
    private String marca;
    private String modelo;
    private int anio;
    private double velocidadMaxima;

    public Vehiculo() {
    }

    public Vehiculo(String marca, String modelo, int anio, double velocidadMaxima) {
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.velocidadMaxima = velocidadMaxima;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public double getVelocidadMaxima() {
        return velocidadMaxima;
    }

    public void setVelocidadMaxima(double velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }

    public void encender(){
        System.out.println("encendido");
    }

    public void apagar(){
        System.out.println("apagado");
    }

    public StringBuilder mostarInfo(){
        StringBuilder sb = new StringBuilder();
        sb.append("Marca: ").append(marca);
        sb.append("\n");
        sb.append("Modelo: ").append(modelo);
        sb.append("\n");
        sb.append("Año: ").append(anio);
        sb.append("\n");
        sb.append("Velocidad maxima: ").append(velocidadMaxima);
        sb.append("\n");
        return sb;
    }
}
