import java.util.ArrayList;
import java.util.List;

public class RecomendacionPorEdad extends Recomendacion {
    String edad;
    List<String> peliculas;

    public RecomendacionPorEdad(String titulo, String edad) {
        super(titulo);
        this.edad = edad;
        this.peliculas = new ArrayList<>();
        cargarPeliculas();
    }

    private void cargarPeliculas() {
        if (edad.equalsIgnoreCase("18+")) {
            peliculas.add("El lobo de Wall Street");
            peliculas.add("Pulp Fiction");
            peliculas.add("Joker");
            peliculas.add("Fight Club");
            peliculas.add("Scarface");
            peliculas.add("The Godfather");
            peliculas.add("Goodfellas");
            peliculas.add("The Irishman");
            peliculas.add("American Psycho");
            peliculas.add("Taxi Driver");
        } else if (edad.equalsIgnoreCase("Todo público")) {
            peliculas.add("Toy Story");
            peliculas.add("Frozen");
            peliculas.add("Buscando a Nemo");
            peliculas.add("Up");
            peliculas.add("The Lion King");
            peliculas.add("Moana");
            peliculas.add("Encanto");
            peliculas.add("Coco");
            peliculas.add("Shrek");
            peliculas.add("Zootopia");
        }
    }

    public void mostrarPeliculas() {
        System.out.println("Películas recomendadas para edad " + edad + ":");
        for (String p : peliculas) {
            System.out.println("- " + p);
        }
    }

    @Override
    public String mostrar() {
        return "¡Si tienes más de 18 años " + edad + ", te recomendamos ver: " + titulo + "!";
    }
}
