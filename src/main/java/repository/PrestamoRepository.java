package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Libros;
import model.Prestamos;
import model.Socios;
public class PrestamoRepository {

    private LibroRepository libroRepository = new LibroRepository();
    private SocioRepository socioRepository = new SocioRepository();

    public void realizarPrestamo(String isbnLibro, long idSocio, LocalDate fechaDevolucionPrevista) {

        try (Connection conexion = Conexion.getConnection()) {

            Libros libroSeleccionado = libroRepository.buscarPorISBN(isbnLibro);
            if (libroSeleccionado == null) {
                System.out.println("Libro no encontrado.");
                return;
            }

            if (libroSeleccionado.getCantidad_disponible() <= 0) {
                System.out.println("El libro no está disponible para préstamo.");
                return;
            }

            Socios socioSeleccionado = socioRepository.buscarSocio(idSocio);
            if (socioSeleccionado == null) {
                System.out.println("Socio no encontrado.");
                return;
            }

            String sqlInsertarPrestamo = "INSERT INTO prestamos (libro_isbn, socio_id, fecha_prestamo, fecha_devolucion_prevista, estado) VALUES (?, ?, ?, ?, 'PRESTADO')";
            PreparedStatement sentenciaPreparadaInsertarPrestamo = conexion.prepareStatement(sqlInsertarPrestamo);

            sentenciaPreparadaInsertarPrestamo.setString(1, libroSeleccionado.getIsbn());
            sentenciaPreparadaInsertarPrestamo.setLong(2, socioSeleccionado.getId());
            sentenciaPreparadaInsertarPrestamo.setDate(3, java.sql.Date.valueOf(LocalDate.now()));
            sentenciaPreparadaInsertarPrestamo.setDate(4, java.sql.Date.valueOf(fechaDevolucionPrevista));

            sentenciaPreparadaInsertarPrestamo.executeUpdate();

            libroSeleccionado.setCantidad_disponible(libroSeleccionado.getCantidad_disponible() - 1);
            libroRepository.actualizarLibro(libroSeleccionado);

            System.out.println("Préstamo realizado con éxito.");

        } catch (Exception excepcion) {
            excepcion.printStackTrace();
        }
    }

    public void devolverLibro(int idPrestamo) {
        try (Connection conexion = Conexion.getConnection()) {

            String sqlBuscarPrestamo = "SELECT * FROM prestamos WHERE id = ? AND estado = 'PRESTADO'";
            PreparedStatement sentenciaPreparadaBuscarPrestamo = conexion.prepareStatement(sqlBuscarPrestamo);
            sentenciaPreparadaBuscarPrestamo.setInt(1, idPrestamo);
            ResultSet resultadoPrestamo = sentenciaPreparadaBuscarPrestamo.executeQuery();

            if (!resultadoPrestamo.next()) {
                System.out.println("Préstamo no encontrado o ya devuelto.");
                return;
            }

            String isbnLibroPrestamo = resultadoPrestamo.getString("libro_isbn");

            String sqlActualizarPrestamo = "UPDATE prestamos SET estado = 'DEVUELTO', fecha_devolucion_real = ? WHERE id = ?";
            PreparedStatement sentenciaPreparadaActualizarPrestamo = conexion.prepareStatement(sqlActualizarPrestamo);
            sentenciaPreparadaActualizarPrestamo.setDate(1, java.sql.Date.valueOf(LocalDate.now()));
            sentenciaPreparadaActualizarPrestamo.setInt(2, idPrestamo);
            sentenciaPreparadaActualizarPrestamo.executeUpdate();

            Libros libroPrestado = libroRepository.buscarPorISBN(isbnLibroPrestamo);
            if (libroPrestado != null) {
                libroPrestado.setCantidad_disponible(libroPrestado.getCantidad_disponible() + 1);
                libroRepository.actualizarLibro(libroPrestado);
            }

            System.out.println("Libro devuelto correctamente.");

        } catch (Exception excepcion) {
            excepcion.printStackTrace();
        }
    }

    public List<Prestamos> listarPrestamosActivos() {
        List<Prestamos> listaPrestamosActivos = new ArrayList<>();

        try (Connection conexion = Conexion.getConnection()) {

            String sqlListarPrestamosActivos = "SELECT * FROM prestamos WHERE estado = 'PRESTADO'";
            PreparedStatement sentenciaPreparadaListarPrestamos = conexion.prepareStatement(sqlListarPrestamosActivos);
            ResultSet resultadoPrestamosActivos = sentenciaPreparadaListarPrestamos.executeQuery();

            while (resultadoPrestamosActivos.next()) {

                int idPrestamo = resultadoPrestamosActivos.getInt("id");
                String isbnLibroPrestamo = resultadoPrestamosActivos.getString("libro_isbn");
                long idSocioPrestamo = resultadoPrestamosActivos.getLong("socio_id");
                LocalDate fechaPrestamo = resultadoPrestamosActivos.getDate("fecha_prestamo").toLocalDate();
                LocalDate fechaPrevistaDevolucion = resultadoPrestamosActivos.getDate("fecha_devolucion_prevista").toLocalDate();

                Libros libroPrestado = libroRepository.buscarPorISBN(isbnLibroPrestamo);
                Socios socioPrestamo = socioRepository.buscarSocio(idSocioPrestamo);

                Prestamos prestamoActivo = new Prestamos(idPrestamo, libroPrestado, socioPrestamo, fechaPrestamo, fechaPrevistaDevolucion, null, "PRESTADO");
                listaPrestamosActivos.add(prestamoActivo);
            }

        } catch (Exception excepcion) {
            excepcion.printStackTrace();
        }

        return listaPrestamosActivos;
    }

    public List<Prestamos> listarPrestamosPorSocio(long idSocio) {
        List<Prestamos> listaPrestamosSocio = new ArrayList<>();

        try (Connection conexion = Conexion.getConnection()) {

            String sqlListarPrestamosSocio = "SELECT * FROM prestamos WHERE socio_id = ?";
            PreparedStatement sentenciaPreparadaListarPrestamosSocio = conexion.prepareStatement(sqlListarPrestamosSocio);
            sentenciaPreparadaListarPrestamosSocio.setLong(1, idSocio);
            ResultSet resultadoPrestamosSocio = sentenciaPreparadaListarPrestamosSocio.executeQuery();

            while (resultadoPrestamosSocio.next()) {

                int idPrestamo = resultadoPrestamosSocio.getInt("id");
                String isbnLibroPrestamo = resultadoPrestamosSocio.getString("libro_isbn");
                LocalDate fechaPrestamo = resultadoPrestamosSocio.getDate("fecha_prestamo").toLocalDate();
                LocalDate fechaPrevistaDevolucion = resultadoPrestamosSocio.getDate("fecha_devolucion_prevista").toLocalDate();
                java.sql.Date fechaDevolucionRealSQL = resultadoPrestamosSocio.getDate("fecha_devolucion_real");
                LocalDate fechaDevolucionReal = fechaDevolucionRealSQL != null ? fechaDevolucionRealSQL.toLocalDate() : null;
                String estadoPrestamo = resultadoPrestamosSocio.getString("estado");

                Libros libroPrestado = libroRepository.buscarPorISBN(isbnLibroPrestamo);
                Socios socioPrestamo = socioRepository.buscarSocio(idSocio);

                Prestamos prestamoSocio = new Prestamos(idPrestamo, libroPrestado, socioPrestamo, fechaPrestamo, fechaPrevistaDevolucion, fechaDevolucionReal, estadoPrestamo);
                listaPrestamosSocio.add(prestamoSocio);
            }

        } catch (Exception excepcion) {
            excepcion.printStackTrace();
        }

        return listaPrestamosSocio;
    }

}
