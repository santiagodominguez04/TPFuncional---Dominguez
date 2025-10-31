class Empleado {
    String nombre;
    String departamento;
    double salario;
    int edad;
    // Constructor, getters y toString()
    public Empleado(String n, String d, double s, int e) { nombre = n; departamento = d; salario = s; edad = e; }
    public String getNombre() { return nombre; }
    public String getDepartamento() { return departamento; }
    public double getSalario() { return salario; }
    public int getEdad() { return edad; }
    @Override public String toString() { return nombre + " (Salario: " + salario + ")"; }
}
