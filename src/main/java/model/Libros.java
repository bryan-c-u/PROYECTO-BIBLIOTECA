package model;

import java.time.LocalDate;

public class Libros {

    private String isbn;
    private String titulo;
    private Autor autor;
    private LocalDate año_publicacion;
    private int cantidad_disponible;

    public Libros(String isbn, String titulo, Autor autor, LocalDate año_publicacion, int cantidad_disponible) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.autor = autor;
        this.año_publicacion = año_publicacion;
        this.cantidad_disponible = cantidad_disponible;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public Autor getAutor() {
        return autor;
    }

    public LocalDate getAño_publicacion() {
        return año_publicacion;
    }

    public int getCantidad_disponible() {
        return cantidad_disponible;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public void setAño_publicacion(LocalDate año_publicacion) {
        this.año_publicacion = año_publicacion;
    }

    public void setCantidad_disponible(int cantidad_disponible) {
        this.cantidad_disponible = cantidad_disponible;
    }
}
