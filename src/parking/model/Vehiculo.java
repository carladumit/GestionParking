package parking.model;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;

public abstract class Vehiculo {

    private String matricula;
    private LocalDateTime entrada;
    private LocalDateTime salida;
    private ArrayList<Estancia> estancias;

    public Vehiculo(String matricula) {
        this.matricula = matricula;
        this.estancias = new ArrayList<>();
    }

    public void registrarEntrada(){
        if (entrada != null) {
            System.out.println("El vehículo está estacionado");
            return;
        }
        entrada = LocalDateTime.now();
        System.out.println("Entrada registrada: " + entrada);
    }

    public LocalDateTime registrarSalida() {
        if (entrada == null) {
            System.out.println("El vehículo no está estacionado.");
            return null;
        }
        salida = LocalDateTime.now();
        System.out.println("Salida registrada: " + salida);
        return salida;
    }

    public int calcularDuracion(){

        if (entrada == null) {
            System.out.println("Horas inválidas");
            return 0;
        }
        return (int) Duration.between(entrada, LocalDateTime.now()).toMinutes();
    }

    public Estancia crearEstancia() {
        return new Estancia(entrada, LocalDateTime.now());
    }
    public ArrayList<Estancia> getEstancias() {
        return estancias;
    }

    public abstract void gestionarSalida();

    public abstract double calcularImporte(double duracion);

    public abstract String getTipoVehiculo();

    public String getMatricula() {
        return this.matricula;
    }

    public LocalDateTime getEntrada() {
        return entrada;
    }

    public LocalDateTime getSalida() {
        return salida;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public void setEntrada(LocalDateTime entrada) {
        this.entrada = entrada;
    }

    public void setSalida(LocalDateTime salida) {
        this.salida = salida;
    }

    public void setEstancias(ArrayList<Estancia> estancias) {
        this.estancias = estancias;
    }
}
