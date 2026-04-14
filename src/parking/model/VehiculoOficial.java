package parking.model;

import parking.interfaces.IReinicio;

public class VehiculoOficial extends Vehiculo implements IReinicio {

    public VehiculoOficial(String matricula) {
        super(matricula);
    }

    @Override
    public void gestionarSalida() {
        getEstancias().add(crearEstancia());
        setEntrada(null);
    }

    @Override
    public double calcularImporte(double duracion) {
        return 0.0;
    }

    @Override
    public String getTipoVehiculo() {
        return "OFICIAL";
    }

    @Override
    public void reiniciarMes() {
        getEstancias().clear();
    }
}
