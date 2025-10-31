class Libro {
    String titulo;
    String autor;
    int paginas;
    double precio;
    // Constructor, getters y toString()
    public Libro(String t, String a, int p, double pr) { titulo = t; autor = a; paginas = p; precio = pr; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getPaginas() { return paginas; }
    public double getPrecio() { return precio; }
    @Override public String toString() { return "'" + titulo + "' por " + autor; }
}
