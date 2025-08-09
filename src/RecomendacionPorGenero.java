import java.util.ArrayList;
import java.util.List;

public class RecomendacionPorGenero extends Recomendacion {
    String genero;
    List<String> peliculas;

    public RecomendacionPorGenero(String titulo, String genero) {
        super(titulo);
        this.genero = genero;
        this.peliculas = new ArrayList<>();
        cargarPeliculas();
    }

    private void cargarPeliculas() {
        if (genero.equalsIgnoreCase("Acción")) {
            peliculas.add("Mad Max: Fury Road");
            peliculas.add("Gladiator");
            peliculas.add("Die Hard");
            peliculas.add("The Matrix");
            peliculas.add("Inception");
            peliculas.add("The Dark Knight");
            peliculas.add("Avengers: Endgame");
            peliculas.add("Mission: Impossible – Fallout");
            peliculas.add("Black Panther");
            peliculas.add("Thor: Ragnarok");
        } else if (genero.equalsIgnoreCase("Comedia")) {
            peliculas.add("The Hangover");
            peliculas.add("Superbad");
            peliculas.add("21 Jump Street");
            peliculas.add("Deadpool");
            peliculas.add("Step Brothers");
            peliculas.add("Crazy Rich Asians");
            peliculas.add("Jumanji: Welcome to the Jungle");
            peliculas.add("Zombieland");
            peliculas.add("Anchorman");
            peliculas.add("Scary Movie");
        }

    }

    public void mostrarPeliculas() {
        System.out.println("Películas recomendadas de género " + genero + ":");
        for (String p : peliculas) {
            System.out.println("- " + p);
        }
    }

    @Override
    public String mostrar() {
        return "¡Si te gusta el género " + genero + ", prueba ver: " + titulo + "!";
    }
}
