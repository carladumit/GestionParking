package parking;

import parking.logic.Parking;

public class AppParking {
    public static void main(String[] args) {

        int opcion = 0;

        Parking.cargarDatos();
        Parking.mostrarMenu(opcion);

    }
}


