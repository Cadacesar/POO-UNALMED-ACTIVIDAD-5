package hotel;

public class Habitacion {
    public int numeroHabitacion;
    public boolean disponible;
    public double precioDia;
    public Huesped huesped;

    public Habitacion(int numeroHabitacion, boolean disponible, double precioDia) {
        this.numeroHabitacion = numeroHabitacion;
        this.disponible = disponible;
        this.precioDia = precioDia;
    }
}