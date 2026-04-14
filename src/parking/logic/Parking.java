package parking.logic;

import parking.CSVutils.GestionFicherosCSV;
import parking.model.Vehiculo;
import parking.model.VehiculoNoResidente;
import parking.model.VehiculoOficial;
import parking.model.VehiculoResidente;
import java.util.ArrayList;
import java.util.Scanner;

public class Parking {

    public static Scanner sc = new Scanner(System.in);

    public static ArrayList<VehiculoOficial> vehiculosOficiales = new ArrayList<>();
    public static ArrayList<VehiculoResidente> vehiculosResidentes = new ArrayList<>();
    public static ArrayList<Vehiculo> vehiculosEnParking = new ArrayList<>();
    public static ArrayList<Vehiculo> registroEstacionados = new ArrayList<>();

    public static void cargarDatos(){
        vehiculosOficiales = GestionFicherosCSV.cargarVehiculosOficiales("Ficheros/ListaVehiculosOficiales.csv");
        vehiculosResidentes = GestionFicherosCSV.cargarVehiculosResidentes("Ficheros/ListaVehiculosResidentes.csv");
        vehiculosEnParking = GestionFicherosCSV.cargarVehiculosEnParking("Ficheros/VehiculosAparcados.csv");
        registroEstacionados = GestionFicherosCSV.cargarRegistroEstancias("Ficheros/RegistroEstancias.csv");
    }

    public static void mostrarMenu(int opcion) {
        while (opcion != 7) {
            System.out.println("----------------------------");
            System.out.println("          PARKING           ");
            System.out.println("----------------------------");
            System.out.println("[1] Registrar entrada");
            System.out.println("[2] Registrar salida");
            System.out.println("[3] Alta vehículo oficial");
            System.out.println("[4] Alta vehículo residente");
            System.out.println("[5] Comenzar nuevo mes");
            System.out.println("[6] Generar informe de pagos de residentes");
            System.out.println("[7] Salir");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Debes introducir un número válido.");
                continue;
            }

            switch (opcion) {
                case 1:
                    registrarEntrada(registrarMatricula());
                    break;
                case 2:
                    registrarSalida(registrarMatricula());
                    break;
                case 3:
                    altaOficial(registrarMatricula());
                    break;
                case 4:
                    altaResidente(registrarMatricula());
                    break;
                case 5:
                    comenzarMes();
                    break;
                case 6:
                    GestionFicherosCSV.informePagosResidentes(registrarNombreFichero());
                    break;
                case 7:
                    GestionFicherosCSV.guardarVehiculosOficiales(vehiculosOficiales);
                    GestionFicherosCSV.guardarVehiculosResidentes(vehiculosResidentes);
                    GestionFicherosCSV.guardarVehiculosEnParking(vehiculosEnParking);
                    GestionFicherosCSV.guardarRegistroEstancias(registroEstacionados);
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opción incorrecta.");
                    break;
            }
        }
    }


    public static String registrarMatricula() {
        System.out.print("Introduce la matrícula: ");
        String texto = sc.nextLine().trim();
        while (texto.isEmpty()) {
            System.out.println("No puede estar vacío. Introduce la matrícula:");
            texto = sc.nextLine().trim();
        }
        return texto;
    }
    public static String registrarNombreFichero() {
        System.out.print("Introduce el nombre del fichero a generar: ");
        String texto = sc.nextLine().trim();
        while (texto.isEmpty()) {
            System.out.println("No puede estar vacío. Introduce la matrícula:");
            texto = sc.nextLine().trim();
        }
        return texto;
    }

    public static void registrarEntrada(String matricula) {
        for (Vehiculo v : vehiculosEnParking) {
            if (v.getMatricula().equalsIgnoreCase(matricula)) {
                System.out.println("El vehículo ya está estacionado.");
                return;
            }
        }
        for (VehiculoOficial v : vehiculosOficiales){
            if (matricula.equalsIgnoreCase(v.getMatricula())) {
                addEntrada(v);
                return;
            }
        }
        for (VehiculoResidente v : vehiculosResidentes) {
            if (matricula.equalsIgnoreCase(v.getMatricula())) {
                addEntrada(v);
                return;
            }
        }
        Vehiculo vnr = new VehiculoNoResidente(matricula);
        addEntrada(vnr);
    }

    public static void addEntrada(Vehiculo v) {
        v.registrarEntrada();
        vehiculosEnParking.add(v);
    }

    public static void registrarSalida(String matricula) {
        for (Vehiculo v : vehiculosEnParking) {
            if (matricula.equalsIgnoreCase(v.getMatricula())) {
                v.registrarSalida();
                v.gestionarSalida();
                registroEstacionados.add(v);
                vehiculosEnParking.remove(v);
                return;
            }
        }
            System.out.println("Vehículo no estacionado.");
    }


    public static void altaOficial(String matricula){
        for (VehiculoOficial v : vehiculosOficiales){
            if (matricula.equalsIgnoreCase(v.getMatricula())) {
                System.out.println("Este Vehículo Oficial ya esta registrado.");
                return;
            }
        }
        vehiculosOficiales.add(new VehiculoOficial(matricula));
        System.out.println("Vehículo Oficial registrado correctamente.");
    }

    public static void altaResidente(String matricula){
        for (VehiculoResidente v : vehiculosResidentes){
            if (matricula.equalsIgnoreCase(v.getMatricula())) {
                System.out.println("Este Vehículo Residente ya esta registrado.");
                return;
            }
        }
        vehiculosResidentes.add(new VehiculoResidente(matricula));
        System.out.println("Vehículo Residente registrado correctamente.");
    }

    public static void comenzarMes() {
        GestionFicherosCSV.informePagosResidentes(registrarNombreFichero());
        for (VehiculoOficial vo : vehiculosOficiales) {
            vo.reiniciarMes();
        }
        for (VehiculoResidente vr : vehiculosResidentes) {
            vr.reiniciarMes();
        }
        System.out.println("Mes reiniciado.");
        GestionFicherosCSV.vaciarRegistroEstancias();
    }

}