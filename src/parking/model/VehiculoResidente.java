package parking.model;

import parking.interfaces.IReinicio;

public class VehiculoResidente extends Vehiculo implements IReinicio {

    private final double PRECIO_MINUTO = 0.002;
    private int tiempoAcumulado = 0;

    public VehiculoResidente(String matricula) {
        super(matricula);
    }

    @Override
    public void gestionarSalida() {
        tiempoAcumulado += calcularDuracion();
        getEstancias().add(crearEstancia());
        setEntrada(null);
    }

    @Override
    public String getTipoVehiculo() {
        return "RESIDENTE";
    }

    @Override
    public void reiniciarMes() {
        tiempoAcumulado = 0;
        getEstancias().clear();
    }
    public double calcularImporte(double duracion){
        return duracion * PRECIO_MINUTO;
    }

    public double calcularPagoTotal() {
        return calcularImporte(tiempoAcumulado);
    }

    public int getTiempoAcumulado() {
        return tiempoAcumulado;
    }

}
