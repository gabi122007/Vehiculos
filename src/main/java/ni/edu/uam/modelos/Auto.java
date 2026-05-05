package ni.edu.uam.modelos;


public class Auto extends Vehiculo{
    private int numeroPuertas;
    private String tipoCombustible;

    public Auto(int numeroPuertas, String tipoCombustible) {
        this.numeroPuertas = numeroPuertas;
        this.tipoCombustible = tipoCombustible;
    }

    public Auto(String marca, String modelo, int anio, double velocidadMaxima, int numeroPuertas, String tipoCombustible) {
        super(marca, modelo, anio, velocidadMaxima);
        this.numeroPuertas = numeroPuertas;
        this.tipoCombustible = tipoCombustible;
    }

    public void mostrarInformacionAuto() {
        mostrarInfoGeneral();
        System.out.println("Velocidad máxima: " + getVelocidadMaxima() + " km/h");
        System.out.println("Puertas: " + numeroPuertas + ", Combustible: " + tipoCombustible);
    }
}
