package hotel;

import java.util.Date;

public class Huesped {
    public String nombres;
    public String apellidos;
    public int documentoIdentidad;
    public Date fechaIngreso;
    public Date fechaSalida;

    public Huesped(String nombres, String apellidos, int documentoIdentidad) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.documentoIdentidad = documentoIdentidad;
    }

    public int obtenerDiasAlojamiento() {
        long diferencia = fechaSalida.getTime() - fechaIngreso.getTime();
        return (int) (diferencia / 86400000L);
    }
}