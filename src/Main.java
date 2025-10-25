import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        ArrayList<String> moviesDB = new ArrayList<>();
        int optionUser;

        System.out.println("Hello and welcome!");

        while (true) {
            System.out.println("""
                    Ingrese una de las opciones:
                      0 - Finalizar el programa
                      1 - Crear/cargar una pelicula
                      2 - Listar las peliculas
                      3 - Buscar pelicula por nombre
                      4 - Editar una pelicula
                      5 - Borrar una pelicula
                    """);

            optionUser = entrada.nextInt();
            entrada.nextLine(); // limpia el salto de línea pendiente

            if (optionUser == 1) {
                createMovie(moviesDB);
            } else if (optionUser == 2) {
                listMovies(moviesDB);
            } else if (optionUser == 3) {
                searchMovie(moviesDB);

            }
            else if (optionUser == 4) {
                editMovie(moviesDB);
            }
            else if (optionUser == 5) {
                deleteMovie(moviesDB);
            } else if (optionUser == 0) {
                System.out.println("Gracias por usar nuestra app");
                break;
            } else {
                System.out.println("Opción no válida. Intente nuevamente.");
            }
        }
    }

    // Crear una pelicula
    public static void createMovie(ArrayList<String> movies) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese el nombre de la Pelicula: ");
        String nombre = entrada.nextLine();
        movies.add(nombre);
        System.out.println("Pelicula creada exitosamente ✅");
    }

    // Listar Peliculas
    public static void listMovies(ArrayList<String> movies) {
        if (movies.isEmpty()) {
            System.out.println("No existen peliculas ❌");
        } else {
            System.out.println("Listado de Peliculas:");
            for (String movie : movies) {
                System.out.println("- " + movie);
            }
        }
    }

    // Buscar película por nombre
    public static void searchMovie(ArrayList<String> movies) {
        Scanner entrada = new Scanner(System.in);

        if (movies.isEmpty()) {
            System.out.println("No existen peliculas ❌");
            return;
        }

        System.out.print("Ingrese el nombre de la pelicula a buscar: ");
        String nombre = entrada.nextLine();

        boolean found = false;
        for (String movie : movies) {
            if (movie.equalsIgnoreCase(nombre)) {
                System.out.println("✅ La pelicula '" + movie + "' está en la lista.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("❌ La pelicula no se encuentra en la lista.");
        }
    }

    // Borrar una pelicula
    public static void deleteMovie(ArrayList<String> movies) {
        Scanner entrada = new Scanner(System.in);

        if (movies.isEmpty()) {
            System.out.println("No existen peliculas ❌");
            return;
        }

        System.out.print("Ingrese el nombre de la Pelicula a borrar: ");
        String nombre = entrada.nextLine();

        if (movies.remove(nombre)) {
            System.out.println("Pelicula eliminada exitosamente ✅");
        } else {
            System.out.println("No se encontró la pelicula. Verifique el nombre. ❌");
        }
    }

    public static void editMovie(ArrayList<String> movies) {
        Scanner entrada = new Scanner(System.in);

        if (movies.isEmpty()) {
            System.out.println("No existe la pelicula ❌");
            return;
        }
        System.out.print("Ingrese el nombre de la película que desea editar: ");
        String nombre = entrada.nextLine();
        boolean found = false;

        for (int i = 0; i < movies.size(); i++) {
            if (movies.get(i).equalsIgnoreCase(nombre)) {
                System.out.print("Ingrese el nuevo nombre de la película: ");
                String nuevoNombre = entrada.nextLine();

                movies.set(i, nuevoNombre);
                System.out.println("✅ La película se editó correctamente.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("❌ La película no se encontró en la lista.");
        }
    }

    }

