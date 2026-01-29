package com.empresa.gestion.service;

import java.util.ArrayList;

import com.empresa.gestion.model.Libro;

public class Biblioteca {
    private ArrayList<Libro> coleccion = new ArrayList<>();

    // Método para agregar un libro a la colección
    public void agregarLibro(Libro libro) {
        coleccion.add(libro);
        System.out.println("Libro agregado correctamente ");
    }

    public void buscarLibroPorTitulo(String titulo) {
        for (Libro libro : coleccion) {
            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                System.out.println("Libro encontrado: ");
                System.out.println("Titulo: " + libro.getTitulo());
                System.out.println("Autor: " + libro.getAutor());
                System.out.println("Año Publicacion: " + libro.getAnioPublicacion());
                System.out.println("Disponible: " + libro.isDisponible());
                System.out.println("ISBN: " + libro.getIsbn());
                return;
            }
        }
        System.out.println("No se encontró un libro con el título proporcionado.");
    }

    // Método para eliminar un libro por su ISBN
    public void eliminarLibro(String isbnLibros) {
        for (int i = 0; i < coleccion.size(); i++) {
            if (coleccion.get(i).getIsbn().equals(isbnLibros)) {
                coleccion.remove(i);
                System.out.println("Libro eliminado correctamente.");
                return;
            }
        }
        System.out.println("No se encontró un libro con ese ISBN.");
    }

    // Método para mostrar todos los libros en la colección
    public void mostrarLibros() {
        for (Libro libro : coleccion) {
            System.out.println("Titulo: " + libro.getTitulo());
            System.out.println("Autor: " + libro.getAutor());
            System.out.println("Año Publicacion:  " + libro.getAnioPublicacion());
            System.out.println("Disponible: " + libro.isDisponible());
            System.out.println("ISBN: " + libro.getIsbn());
            System.out.println("------------------------");
        }

    }
}
