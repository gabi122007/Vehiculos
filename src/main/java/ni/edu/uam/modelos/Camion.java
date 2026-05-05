package ni.edu.uam.modelos;


public class Camion extends Vehiculo {
    private int capacidadCarga;
    private int numeroEjes;

    public Camion(int capacidadCarga, int numeroEjes) {
        this.capacidadCarga = capacidadCarga;
        this.numeroEjes = numeroEjes;
    }

    public Camion(String marca, String modelo, int anio, double velocidadMaxima, int capacidadCarga, int numeroEjes) {
        super(marca, modelo, anio, velocidadMaxima);
        this.capacidadCarga = capacidadCarga;
        this.numeroEjes = numeroEjes;
    }

    public void mostrarInformacionCamion() {
        mostrarInfoGeneral();
        System.out.println("Velocidad máxima: " + getVelocidadMaxima() + " km/h");
        System.out.println("Capacidad de carga: " + capacidadCarga + " kg, Ejes: " + numeroEjes);
    }
}
