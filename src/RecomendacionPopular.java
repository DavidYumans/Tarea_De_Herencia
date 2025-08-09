import java.util.ArrayList;
import java.util.List;

public class RecomendacionPopular extends Recomendacion {
    int ranking;
    List<String> peliculas;

    public RecomendacionPopular(String titulo, int ranking) {
        super(titulo);
        this.ranking = ranking;
        this.peliculas = new ArrayList<>();
        cargarPeliculas();
    }

    private void cargarPeliculas() {
        peliculas.add("Oppenheimer");
        peliculas.add("Barbie");
        peliculas.add("Spider-Man No Way Home");
        peliculas.add("John Wick 4");
        peliculas.add("Avatar: The Way of Water");
        peliculas.add("Top Gun: Maverick");
        peliculas.add("Batman vs Superman");
        peliculas.add("Guardianes de la Galaxia Vol. 3");
        peliculas.add("Fast X");
        peliculas.add("The Super Mario Bros. Movie");
    }

    public void mostrarPeliculas() {
        System.out.println("Películas populares de la semana:");
        for (String p : peliculas) {
            System.out.println("- " + p);
        }
    }

    @Override
    public String mostrar() {
        return titulo + " está en el top " + ranking + " de esta semana. ¡No te lo pierdas!";
    }
}
