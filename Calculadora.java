public class Calculadora {
    private String historial;
    private static int totalOperaciones = 0;

    public Calculadora() {
        this.historial = "";
    }

    public int sumaar(int a, int b) {
        int resultado = a + b;
        totalOperaciones++;
        historial += a + " + " + b + " = " + resultado + "\n";
        return resultado;
    }

    public double sumaar(double a, double b) {
        double resultado = a + b;
        totalOperaciones++;
        historial += a + " + " + b + " = " + resultado + "\n";
        return resultado;
    }

    public double restar(double a, double b) {
        double resultado = a - b;
        totalOperaciones++;
        historial += a + " - " + b + " = " + resultado + "\n";
        return resultado;
    }

    public int sumar(int a, int b, int c) {
        return sumaar(a, b) + c;
    }

    public static int getTotalOperaciones() {
        return totalOperaciones;
    }

    public void mostrarHistorial() {
        System.out.println(historial);
    }
}
