class Producto {
    String nombre;
    String categoria;
    double precio;
    int stock;
    // Constructor, getters y toString()
    public Producto(String n, String c, double p, int s) { nombre = n; categoria = c; precio = p; stock = s; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    @Override public String toString() { return nombre + " ($" + precio + ")"; }
}
