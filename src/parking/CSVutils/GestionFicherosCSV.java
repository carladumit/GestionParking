package parking.CSVutils;

import java.io.*;
import parking.model.*;
import parking.logic.Parking;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class GestionFicherosCSV {

    public static ArrayList<VehiculoOficial> cargarVehiculosOficiales(String ruta) {
        ArrayList<VehiculoOficial> vehiculos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String matricula;
            br.readLine();

            while ((matricula = br.readLine()) != null) {
                vehiculos.add(new VehiculoOficial(matricula));
            }

        } catch (IOException e) {
            System.out.println("Error leyendo el archivo." + e.getMessage());
        }
        return vehiculos;
    }

    public static ArrayList<VehiculoResidente> cargarVehiculosResidentes(String ruta) {
        ArrayList<VehiculoResidente> vehiculos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            String matricula;
            br.readLine();

            while ((matricula = br.readLine()) != null) {
                vehiculos.add(new VehiculoResidente(matricula));
            }

        } catch (IOException e) {
            System.out.println("Error leyendo el archivo." + e.getMessage());
        }
        return vehiculos;
    }

    public static void guardarVehiculosOficiales(ArrayList<VehiculoOficial> vehiculos) {
        File ruta = new File ("Ficheros/ListaVehiculosOficiales.csv");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {

            bw.write("matricula");
            bw.newLine();

            for(VehiculoOficial v : vehiculos) {
                bw.write(v.getMatricula());
                bw.newLine();
            }
            System.out.println("Vehículos Oficiales registrados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al escribir en el fichero CSV." + e.getMessage());
        }
    }

    public static void guardarVehiculosResidentes(ArrayList<VehiculoResidente> vehiculos) {
        File ruta = new File ("Ficheros/ListaVehiculosResidentes.csv");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {

            bw.write("matricula");
            bw.newLine();

            for(VehiculoResidente v : vehiculos) {
                bw.write(v.getMatricula());
                bw.newLine();
            }
            System.out.println("Vehículos Residentes registrados correctamente.");

        } catch (IOException e) {
            System.out.println("Error al escribir en el fichero CSV." + e.getMessage());
        }
    }

    public static ArrayList<Vehiculo> cargarRegistroEstancias (String ruta){
        ArrayList<Vehiculo> vehiculos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            br.readLine();
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos.length < 5) continue;

                String tipoVehiculo = datos[0];
                String matricula = datos[1];
                LocalDateTime entrada = LocalDateTime.parse(datos[2]);
                LocalDateTime salida = LocalDateTime.parse(datos[3]);
                int duracion = Integer.parseInt(datos[4]);
                Vehiculo v;

                if (tipoVehiculo.equalsIgnoreCase("OFICIAL")) {
                    v = new VehiculoOficial(matricula);
                } else if (tipoVehiculo.equalsIgnoreCase("RESIDENTE")) {
                    v = new VehiculoResidente(matricula);
                } else {
                    v = new VehiculoNoResidente(matricula);
                }
                v.setEntrada(entrada);
                v.setSalida(salida);
                vehiculos.add(v);
            }

        } catch (IOException e) {
            System.out.println("Error leyendo el archivo." + e.getMessage());
        }
        return vehiculos;
    }

    public static void guardarRegistroEstancias(ArrayList<Vehiculo> vehiculos) {
        File ruta = new File ("Ficheros/RegistroEstancias.csv");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta, true))) {
            if (!ruta.exists() || ruta.length() == 0) {
                bw.write("tipoVehiculo,matricula,entrada,salida,duracionEstancia(min)");
                bw.newLine();
            }
            for(Vehiculo v : vehiculos) {
                for (Estancia e : v.getEstancias()) {
                    bw.write(v.getTipoVehiculo() + "," + v.getMatricula() + "," + e.getEntrada() + "," + e.getSalida() + "," + e.getDuracionMinutos());
                    bw.newLine();
                }
            }
            System.out.println("Estancias registradas correctamente.");

        } catch (IOException e) {
            System.out.println("Error al escribir en el fichero CSV." + e.getMessage());
        }
    }

    public static void vaciarRegistroEstancias() {

        File archivo = new File("Ficheros/RegistroEstancias.csv");

            try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
                bw.write("tipoVehiculo,matricula,entrada,salida,duracionEstancia(min)");
                bw.newLine();
        } catch (IOException e) {
            System.out.println("Error al vaciar el archivo: " + e.getMessage());
        }
    }

    public static ArrayList<Vehiculo> cargarVehiculosEnParking(String ruta) {
        ArrayList<Vehiculo> vehiculos = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(ruta))) {
            br.readLine();
            String linea;

            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length < 3) continue;

                String tipoVehiculo = datos[0];
                String matricula = datos[1];
                LocalDateTime entrada = LocalDateTime.parse(datos[2]);
                Vehiculo v;

                if (tipoVehiculo.equalsIgnoreCase("OFICIAL")) {
                    v = new VehiculoOficial(matricula);
                } else if (tipoVehiculo.equalsIgnoreCase("RESIDENTE")) {
                    v = new VehiculoResidente(matricula);
                } else {
                    v = new VehiculoNoResidente(matricula);
                }
                v.setEntrada(entrada);
                vehiculos.add(v);
            }

        } catch (IOException e) {
            System.out.println("Error leyendo el archivo." + e.getMessage());
        }
        return vehiculos;
    }

    public static void guardarVehiculosEnParking(ArrayList<Vehiculo> vehiculos) {
        File ruta = new File("Ficheros/VehiculosAparcados.csv");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
            if (!ruta.exists() || ruta.length() == 0) {
                bw.write("tipoVehiculo;matricula;entrada");
                bw.newLine();
            }
            for (Vehiculo v : vehiculos) {
                if (v.getEntrada() != null && v.getSalida() == null) {
                    bw.write(v.getTipoVehiculo() + ";" + v.getMatricula() + ";" + v.getEntrada());
                    bw.newLine();
                }
            }
            System.out.println("Estado actual del parking guardado correctamente.");

        } catch (IOException e) {
            System.out.println("Error al escribir en el fichero CSV." + e.getMessage());
        }
    }

    public static void informePagosResidentes (String ruta) {
        ruta = "Ficheros/" + ruta;

        try(PrintWriter w = new PrintWriter(new FileWriter(ruta))) {
            w.printf("%-10s %-25s %-15s%n", "Matrícula", "Tiempo estacionado (min.)", "Cantidad a pagar");

            File estancias = new File("Ficheros/RegistroEstancias.csv");

            for (VehiculoResidente vr: Parking.vehiculosResidentes) {
                int tiempo = 0;

                if (estancias.exists()) {
                    try (BufferedReader br = new BufferedReader(new FileReader(estancias))) {
                        String linea;
                        br.readLine();

                        while ((linea = br.readLine()) != null) {
                            String[] datos = linea.split(",");
                            if (datos.length < 5) continue;

                            String matricula = datos[1];
                            int duracion = Integer.parseInt(datos[4]);

                            if (matricula.equalsIgnoreCase(vr.getMatricula())) {
                                tiempo += duracion;
                            }
                        }
                    } catch (IOException e) {
                        System.out.println("Error leyendo estancias: " + e.getMessage());
                    }
                }

                for (Vehiculo v : Parking.vehiculosEnParking) {
                    if (v.getMatricula().equalsIgnoreCase(vr.getMatricula())) {
                        int duracionActual = (int) Duration.between(v.getEntrada(), LocalDateTime.now()).toMinutes();
                        tiempo += duracionActual;
                        break;
                    }
                }
                w.printf("%-10s %-25s %-15.2f%n", vr.getMatricula(), tiempo, vr.calcularImporte(tiempo));
            }
        }catch (IOException e) {
            System.out.println("Error al escribir en el fichero CSV." + e.getMessage());
        }
    }
}