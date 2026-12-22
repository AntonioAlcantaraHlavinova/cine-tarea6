import java.util.ArrayList;
import java.util.List;

public class Cine {
    private List<Pelicula> peliculas;

    public Cine() {
        this.peliculas = new ArrayList<>();
    }

    public List<Pelicula> getPeliculas() {
        return peliculas;
    }

    public void agregarPelicula(Pelicula pelicula) {
        if (pelicula != null) {
            peliculas.add(pelicula);
        }
    }

    public List<Pelicula> buscarPorDirector(String director) {
        List<Pelicula> resultado = new ArrayList<>();
        if (director == null) {
            return resultado;
        }
        for (Pelicula p : peliculas) {
            if (p.getDirector().equalsIgnoreCase(director)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    public Entrada venderEntrada(String titulo, double precio) {
        for (Pelicula p : peliculas) {
            if (p.getTitulo().equalsIgnoreCase(titulo)) {
                return new Entrada(p, precio);
            }
        }
        return null;
    }

    public List<Pelicula> listarPorAnio(int anio) {
        List<Pelicula> resultado = new ArrayList<>();
        for (Pelicula p : peliculas) {
            if (p.getAnio() == anio) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}