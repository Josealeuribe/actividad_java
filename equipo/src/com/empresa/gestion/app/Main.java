package com.empresa.gestion.app;

import java.util.Scanner;

import com.empresa.gestion.model.Libro;
import com.empresa.gestion.service.Biblioteca;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int opcion = 0;

        while (opcion != 5) {
            System.out.println("Seleccione una opcion:");
            System.out.println("1. Agregar libro");
            System.out.println("2. Buscar libro por titulo");
            System.out.println("3. Eliminar libro por ISBN");
            System.out.println("4. Mostrar todos los libros");
            System.out.println("5. Salir");

            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el titulo del libro: ");
                    String titulo = scanner.nextLine();

                    System.out.println("Ingrese el autor del libro: ");
                    String autor = scanner.nextLine();

                    System.out.println("Ingrese el año de publicacion: ");
                    int anioPublicacion = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Ingrese el ISBN del libro: ");
                    String isbn = scanner.nextLine();

                    Libro libro = new Libro(titulo, anioPublicacion, autor, true, isbn);
                    biblioteca.agregarLibro(libro);
                    break;

                case 2:
                    System.out.println("Ingrese el titulo del libro a buscar: ");
                    String tituloBuscar = scanner.nextLine();
                    biblioteca.buscarLibroPorTitulo(tituloBuscar);
                    break;

                case 3:
                    System.out.println("Ingrese el ISBN del libro a eliminar: ");
                    String isbnEliminar = scanner.nextLine();
                    biblioteca.eliminarLibro(isbnEliminar);
                    break;

                case 4:
                    biblioteca.mostrarLibros();
                    break;

                case 5:
                    System.out.println("Saliendo del programa.");
                    break;

                default:
                    System.out.println("Opcion no valida. Intente de nuevo.");
            }
        }

        scanner.close();
    }
}
