package parking.model;

import java.time.Duration;
import java.time.LocalDateTime;

public class Estancia {

    private LocalDateTime entrada;
    private LocalDateTime salida;

    public Estancia(LocalDateTime entrada, LocalDateTime salida){

        if (entrada == null || salida == null) {
            throw new IllegalArgumentException("La entrada o la salida no pueden estar vacías");
        }
        if (salida.isBefore(entrada)) {
            throw new IllegalArgumentException("La salida no puede ser anterior a la entrada.");
        }
        this.entrada = entrada;
        this.salida = salida;
    }

    public LocalDateTime getEntrada() {
        return entrada;
    }

    public LocalDateTime getSalida() {
        return salida;
    }

    public int getDuracionMinutos(){
        if (entrada == null) {
            throw new IllegalStateException("Horas inválidas");
        }
        return (int) Duration.between(entrada, salida).toMinutes();
    }

}
