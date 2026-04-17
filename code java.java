import java.util.*; 

interface Operable {
    void iniciarOperacion();
    void finalizarOperacion();
}


abstract class UnidadEntrega {
    protected String identificador;
    protected String nombre;
    protected double capacidadCarga;
    protected String zonaOperacion;

    public UnidadEntrega(String id, String nombre, double capacidad, String zona) {
        this.identificador = id;
        this.nombre = nombre;
        this.capacidadCarga = capacidad;
        this.zonaOperacion = zona;
    }

    public void mostrarInformacion() {
        System.out.println("ID: " + identificador);
        System.out.println("Nombre: " + nombre);
        System.out.println("Capacidad: " + capacidadCarga);
        System.out.println("Zona: " + zonaOperacion);
    }

    public abstract void realizarEntrega();
}


class Bicicleta extends UnidadEntrega implements Operable {
    private boolean tieneCanasta;
    private String tipoPedaleo;

    public Bicicleta(String id, String nombre, double capacidad, String zona,
                     boolean canasta, String pedaleo) {
        super(id, nombre, capacidad, zona);
        this.tieneCanasta = canasta;
        this.tipoPedaleo = pedaleo;
    }

    public void realizarEntrega() {
        System.out.println("Entrega bicicleta");
    }

    public void iniciarOperacion() {
        System.out.println("Bicicleta iniciando operación");
    }

    public void finalizarOperacion() {
        System.out.println("Bicicleta finalizando operación");
    }
}


class Motocicleta extends UnidadEntrega implements Operable {
    private int cilindraje;

    public Motocicleta(String id, String nombre, double capacidad, String zona,
                       int cilindraje) {
        super(id, nombre, capacidad, zona);
        this.cilindraje = cilindraje;
    }

    public void realizarEntrega() {
        System.out.println("Entrega moto ️");
    }

    public void iniciarOperacion() {
        System.out.println("Motocicleta iniciando operación");
    }

    public void finalizarOperacion() {
        System.out.println("Motocicleta finalizando operación");
    }
}


class Drone extends UnidadEntrega implements Operable {
    private double alturaMaxima;
    private double nivelBateria;

    public Drone(String id, String nombre, double capacidad, String zona,
                 double altura, double bateria) {
        super(id, nombre, capacidad, zona);
        this.alturaMaxima = altura;
        this.nivelBateria = bateria;
    }

    public void realizarEntrega() {
        System.out.println("Entrega drone");
    }

    public void iniciarOperacion() {
        System.out.println("Drone iniciando operación");
    }

    public void finalizarOperacion() {
        System.out.println("Drone finalizando operación");
    }
}


public class Main {
    public static void main(String[] args) {

        List<UnidadEntrega> unidades = new ArrayList<>();

        unidades.add(new Bicicleta("B1", "angel", 10, "Centro", true, "Manual"));
        unidades.add(new Motocicleta("M1", "juan", 50, "Norte", 150));
        unidades.add(new Drone("D1", "javier", 5, "Sur", 100, 80));

        for (UnidadEntrega u : unidades) {
            u.mostrarInformacion();
            u.realizarEntrega();
            System.out.println("-------------------");
        }
    }
}