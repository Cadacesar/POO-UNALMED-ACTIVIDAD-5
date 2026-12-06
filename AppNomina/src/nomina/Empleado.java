package nomina;

public class Empleado {
    public String nombre;
    public String apellidos;
    public String cargo;
    public String genero;
    public double salarioDia;
    public int diasTrabajados;
    public double otrosIngresos;
    public double pagosSalud;
    public double aportePensiones;

    public Empleado(String nombre, String apellidos, String cargo, String genero,
                    double salarioDia, int diasTrabajados, double otrosIngresos,
                    double pagosSalud, double aportePensiones) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.cargo = cargo;
        this.genero = genero;
        this.salarioDia = salarioDia;
        this.diasTrabajados = diasTrabajados;
        this.otrosIngresos = otrosIngresos;
        this.pagosSalud = pagosSalud;
        this.aportePensiones = aportePensiones;
    }

    public double calcularNomina() {
        return (salarioDia * diasTrabajados) + otrosIngresos - pagosSalud - aportePensiones;
    }
}