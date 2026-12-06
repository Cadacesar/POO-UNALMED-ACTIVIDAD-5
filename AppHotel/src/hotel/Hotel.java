package hotel;

import java.text.SimpleDateFormat;
import java.util.Vector;

public class Hotel {
    public Vector<Habitacion> listaHabitaciones;

    public Hotel() {
        listaHabitaciones = new Vector<>();
        for (int i = 1; i <= 5; i++) {
            listaHabitaciones.add(new Habitacion(i, true, 120000));
        }
        for (int i = 6; i <= 10; i++) {
            listaHabitaciones.add(new Habitacion(i, true, 160000));
        }
    }

    public String buscarFechaIngresoHabitacion(int numero) {
        Habitacion h = listaHabitaciones.elementAt(numero - 1);
        SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
        return formato.format(h.huesped.fechaIngreso);
    }

    public boolean buscarHabitacionOcupada(int numero) {
        Habitacion h = listaHabitaciones.elementAt(numero - 1);
        return !h.disponible;
    }
}