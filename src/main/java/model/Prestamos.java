package model;

import java.time.LocalDate;

public class Prestamos {

    private int id;
    private Libros libro;
    private Socios socio;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucionPrevista;
    private LocalDate fechaDevolucionReal;
    private String estado; 

    public Prestamos(int id, Libros libro, Socios socio, LocalDate fechaPrestamo,
            LocalDate fechaDevolucionPrevista, LocalDate fechaDevolucionReal, String estado) {
        this.id = id;
        this.libro = libro;
        this.socio = socio;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucionPrevista = fechaDevolucionPrevista;
        this.fechaDevolucionReal = fechaDevolucionReal; 
        this.estado = estado;
    }

    public int getId() {
        return id;
    }

    public Libros getLibro() {
        return libro;
    }

    public Socios getSocio() {
        return socio;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucionPrevista() {
        return fechaDevolucionPrevista;
    }

    public LocalDate getFechaDevolucionReal() {
        return fechaDevolucionReal;
    }

    public String getEstado() {
        return estado;
    }

    
    public void setLibro(Libros libro) {
        this.libro = libro;
    }

    public void setSocio(Socios socio) {
        this.socio = socio;
    }

    public void setFechaPrestamo(LocalDate fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public void setFechaDevolucionPrevista(LocalDate fechaDevolucionPrevista) {
        this.fechaDevolucionPrevista = fechaDevolucionPrevista;
    }

    public void setFechaDevolucionReal(LocalDate fechaDevolucionReal) {
        this.fechaDevolucionReal = fechaDevolucionReal;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
