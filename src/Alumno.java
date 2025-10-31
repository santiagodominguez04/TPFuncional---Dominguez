class Alumno {
    String nombre;
    double nota;
    String curso;
    // Constructor, getters y toString()
    public Alumno(String n, double nt, String c) { nombre = n; nota = nt; curso = c; }
    public String getNombre() { return nombre; }
    public double getNota() { return nota; }
    public String getCurso() { return curso; }
    @Override public String toString() { return nombre + " (" + nota + ")"; }
}
