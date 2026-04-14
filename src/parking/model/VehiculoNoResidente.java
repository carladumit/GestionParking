package parking.model;

public class VehiculoNoResidente extends Vehiculo {

    private final double PRECIO_MINUTO = 0.02;
    private int minutos = 0;

    public VehiculoNoResidente(String matricula) {
        super(matricula);
    }

    @Override
    public void gestionarSalida() {
        minutos = calcularDuracion();
        double importe = calcularImporte(minutos);
        System.out.println("Importe a pagar: " + importe + " € por " + minutos + " minutos.");
        getEstancias().add(crearEstancia());
        setEntrada(null);
    }

    @Override
    public double calcularImporte(double duracion) {
        return duracion * PRECIO_MINUTO;
    }

    @Override
    public String getTipoVehiculo() {
        return "NO RESIDENTE";
    }
}
