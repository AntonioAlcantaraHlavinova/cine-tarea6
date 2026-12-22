public class Entrada {
    private final Pelicula pelicula;
    private final double precio;

    public Entrada(Pelicula pelicula, double precio) {
        this.pelicula = pelicula;
        this.precio = precio;
    }

    public Pelicula getPelicula() { return pelicula; }
    public double getPrecio() { return precio; }

    @Override
    public String toString() {
        return "Entrada: " + pelicula.getTitulo() + " - " + precio + " €";
    }
}