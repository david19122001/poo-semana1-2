public class Estudiante {
    private int codigo;
    private String nombre;
    private double nota;

    private static int totalEstudiantes = 0;

    public Estudiante() {}

    public Estudiante(int codigo, String nombre, double nota) {
        setCodigo(codigo);
        setNombre(nombre);
        setNota(nota);

        totalEstudiantes++;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

    public static int getTotalEstudiantes() {
        return totalEstudiantes;
    }

    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + " | Nota: " + nota);
    }
}
