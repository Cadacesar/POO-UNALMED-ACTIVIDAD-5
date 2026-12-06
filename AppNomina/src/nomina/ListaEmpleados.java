package nomina;

import java.util.Vector;

public class ListaEmpleados {
    public Vector<Empleado> lista;
    public double totalNomina = 0;

    public ListaEmpleados() {
        lista = new Vector<>();
    }

    public void agregarEmpleado(Empleado e) {
        lista.add(e);
    }

    public double calcularTotalNomina() {
        totalNomina = 0;
        for (int i = 0; i < lista.size(); i++) {
            Empleado e = lista.elementAt(i);
            totalNomina += e.calcularNomina();
        }
        return totalNomina;
    }

    public String[][] obtenerMatriz() {
        String datos[][] = new String[lista.size()][3];
        totalNomina = 0;
        for (int i = 0; i < lista.size(); i++) {
            Empleado e = lista.elementAt(i);
            datos[i][0] = e.nombre;
            datos[i][1] = e.apellidos;
            datos[i][2] = String.format("%.2f", e.calcularNomina());
            totalNomina += e.calcularNomina();
        }
        return datos;
    }

    public String convertirTexto() {
        String texto = "";
        for (int i = 0; i < lista.size(); i++) {
            Empleado e = lista.elementAt(i);
            texto += "Nombre = " + e.nombre + "\n"
                   + "Apellidos = " + e.apellidos + "\n"
                   + "Cargo = " + e.cargo + "\n"
                   + "Género = " + e.genero + "\n"
                   + "Salario por día = $" + e.salarioDia + "\n"
                   + "Días trabajados = " + e.diasTrabajados + "\n"
                   + "Otros ingresos = $" + e.otrosIngresos + "\n"
                   + "Pagos por salud = $" + e.pagosSalud + "\n"
                   + "Aportes pensiones = $" + e.aportePensiones + "\n"
                   + "Salario mensual = $" + String.format("%.2f", e.calcularNomina()) + "\n"
                   + "-----------------------------------------\n";
        }
        texto += "Total nómina = $" + String.format("%.2f", calcularTotalNomina());
        return texto;
    }
}