package javaColecciones;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class HashSetClase {
    public static void crearColeccionLibros() {
        Set<String> coleccionLibros = new HashSet<>();

        //Agregar elementos
        coleccionLibros.add("Cien años de soledad");
        coleccionLibros.add("Cumbres borrascosas");
        coleccionLibros.add("La amiga estupenda");
        coleccionLibros.add("Las mil y una noches");
        coleccionLibros.add("El código DaVinci");

        listarColeccionLibros(coleccionLibros);
        buscarLibro(coleccionLibros);
        calcularNumeroLibros(coleccionLibros);
    }

    public static void listarColeccionLibros(Set<String> coleccionLibros) {
        //Visualizar la colección de libros
        System.out.println("\nMi colección de libros: ");
        for (String libro : coleccionLibros) {
            System.out.println("Libros: " + libro);
        }
    }

    public static void buscarLibro(Set<String> coleccionLibros) {
        //Buscar un libro
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa el nombre de un libro a buscar: ");
        String libroBuscar = scanner.nextLine();

        if (coleccionLibros.contains(libroBuscar)) {
            System.out.println("El libro " + libroBuscar + " está en mi colección");
        } else {
            System.out.println("El libro " + libroBuscar + " no está en mi colección");
        }
    }

    public static void calcularNumeroLibros(Set<String> coleccionLibros) {
        //Visualizar número de libros en mi colección
        System.out.println("Número de libros: " + coleccionLibros.size());
    }
}
