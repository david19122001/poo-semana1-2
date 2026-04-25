public class Estudiante {
    private int codigo;
    private String nombre;
    private double nota;

    public Estudiante() {}

    public Estudiante(int codigo, String nombre, double nota) {
        setCodigo(codigo);
        setNombre(nombre);
        setNota(nota);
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

    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre + " | Nota: " + nota);
    }
}
