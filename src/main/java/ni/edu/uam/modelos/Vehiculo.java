package ni.edu.uam.modelos;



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

    public void encender(String mensaje){
        System.out.println(mensaje+ " Encendido");
    }

    public void apagar(String mensaje){
        System.out.println(mensaje + " apagado");
    }

    public void mostrarInfoGeneral(){
        System.out.println("Automóvil: " + getMarca() + " " + getModelo() + " (" + getAnio() + ")");
    }


}
