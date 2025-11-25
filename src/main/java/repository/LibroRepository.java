package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

import model.Libros;
import model.Autor;
import db.Conexion;

public class LibroRepository {

    AutorRepository autorRepository = new AutorRepository();

    /** Insertar libro */
    public void insertarLibro(Libros libro) {
        String sql = "INSERT INTO libros (isbn, titulo, autor_id, año_publicacion, cantidad_total, cantidad_disponible) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection connection = Conexion.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, libro.getIsbn());
            preparedStatement.setString(2, libro.getTitulo());
            preparedStatement.setLong(3, libro.getAutor().getId());
            preparedStatement.setInt(4, libro.getAño_publicacion().getYear());
            preparedStatement.setInt(5, libro.getCantidad_disponible());
            preparedStatement.setInt(6, libro.getCantidad_disponible());

            preparedStatement.executeUpdate();
            preparedStatement.close();

            System.out.println("Libro ingresado con éxito.");

        } catch (SQLException e) {
            System.out.println("Error al insertar libro:");
            e.printStackTrace();
        }
    }

    public List<Libros> listarLibros() {
        List<Libros> lista = new ArrayList<>();
        String sql = "SELECT l.isbn, l.titulo, l.autor_id, l.año_publicacion, l.cantidad_disponible, a.nombre, a.nacionalidad " +
                     "FROM libros l JOIN autores a ON l.autor_id = a.id";

        try (Connection connection = Conexion.getConnection();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Autor autor = new Autor(resultSet.getLong("autor_id"),
                                        resultSet.getString("nombre"),
                                        resultSet.getString("nacionalidad"));

                Libros libro = new Libros(resultSet.getString("isbn"),
                                          resultSet.getString("titulo"),
                                          autor,
                                          java.time.LocalDate.of(resultSet.getInt("año_publicacion"), 1, 1),
                                          resultSet.getInt("cantidad_disponible"));

                lista.add(libro);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar libros:");
            e.printStackTrace();
        }

        return lista;
    }

    public Libros buscarPorISBN(String isbn) {
        String sql = "SELECT l.isbn, l.titulo, l.autor_id, l.año_publicacion, l.cantidad_disponible, a.nombre, a.nacionalidad " +
                     "FROM libros l JOIN autores a ON l.autor_id = a.id WHERE l.isbn = ?";

        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, isbn);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Autor autor = new Autor(resultSet.getLong("autor_id"),
                                        resultSet.getString("nombre"),
                                        resultSet.getString("nacionalidad"));

                Libros libro = new Libros(resultSet.getString("isbn"),
                                          resultSet.getString("titulo"),
                                          autor,
                                          java.time.LocalDate.of(resultSet.getInt("año_publicacion"), 1, 1),
                                          resultSet.getInt("cantidad_disponible"));

                resultSet.close();
                return libro;
            }

            resultSet.close();

        } catch (SQLException e) {
            System.out.println("Error al buscar libro por ISBN:");
            e.printStackTrace();
        }

        return null;
    }

    public List<Libros> buscarPorTitulo(String titulo) {
        List<Libros> lista = new ArrayList<>();
        String sql = "SELECT l.isbn, l.titulo, l.autor_id, l.año_publicacion, l.cantidad_disponible, a.nombre, a.nacionalidad " +
                     "FROM libros l JOIN autores a ON l.autor_id = a.id WHERE l.titulo LIKE ?";

        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, "%" + titulo + "%");
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Autor autor = new Autor(resultSet.getLong("autor_id"),
                                        resultSet.getString("nombre"),
                                        resultSet.getString("nacionalidad"));

                Libros libro = new Libros(resultSet.getString("isbn"),
                                          resultSet.getString("titulo"),
                                          autor,
                                          java.time.LocalDate.of(resultSet.getInt("año_publicacion"), 1, 1),
                                          resultSet.getInt("cantidad_disponible"));

                lista.add(libro);
            }

            resultSet.close();

        } catch (SQLException e) {
            System.out.println("Error al buscar libro por título:");
            e.printStackTrace();
        }

        return lista;
    }

    public void actualizarLibro(Libros libro) {
        String sql = "UPDATE libros SET titulo = ?, autor_id = ?, año_publicacion = ?, cantidad_disponible = ? WHERE isbn = ?";

        try (Connection connection = Conexion.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, libro.getTitulo());
            preparedStatement.setLong(2, libro.getAutor().getId());
            preparedStatement.setInt(3, libro.getAño_publicacion().getYear());
            preparedStatement.setInt(4, libro.getCantidad_disponible());
            preparedStatement.setString(5, libro.getIsbn());

            int filas = preparedStatement.executeUpdate();
            if (filas > 0) {
                System.out.println("Libro actualizado correctamente.");
            } else {
                System.out.println("No se encontró el libro para actualizar.");
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar libro:");
            e.printStackTrace();
        }
    }

    public void eliminarLibro(String isbn) {
        String sqlVerPrestamos = "SELECT COUNT(*) AS total FROM prestamos WHERE libro_isbn = ? AND estado = 'PRESTADO'";
        String sqlEliminar = "DELETE FROM libros WHERE isbn = ?";

        try (Connection connection = Conexion.getConnection()) {

            
            PreparedStatement preparedStatementVer = connection.prepareStatement(sqlVerPrestamos);
            preparedStatementVer.setString(1, isbn);
            ResultSet resultSet = preparedStatementVer.executeQuery();

            int totalPrestamos = 0;
            if (resultSet.next()) totalPrestamos = resultSet.getInt("total");

            resultSet.close();
            preparedStatementVer.close();

            if (totalPrestamos > 0) {
                System.out.println("No se puede eliminar el libro, tiene préstamos activos.");
                return;
            }

           
            PreparedStatement preparedStatementEliminar = connection.prepareStatement(sqlEliminar);
            preparedStatementEliminar.setString(1, isbn);
            int filas = preparedStatementEliminar.executeUpdate();
            preparedStatementEliminar.close();

            if (filas > 0) {
                System.out.println("Libro eliminado correctamente.");
            } else {
                System.out.println("No se encontró el libro para eliminar.");
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar libro:");
            e.printStackTrace();
        }

    }
    public void listarLibrosPrestados() {
    String sql = "SELECT l.isbn, l.titulo, a.nombre AS nombre_autor, s.nombre AS nombre_socio, " +
                 "s.apellido AS apellido_socio, p.fecha_prestamo, p.fecha_devolucion_prevista " +
                 "FROM prestamos p " +
                 "JOIN libros l ON p.libro_isbn = l.isbn " +
                 "JOIN autores a ON l.autor_id = a.id " +
                 "JOIN socios s ON p.socio_id = s.id " +
                 "WHERE p.estado = 'PRESTADO'";

    try (Connection connection = Conexion.getConnection();
         Statement statement = connection.createStatement();
         ResultSet resultSet = statement.executeQuery(sql)) {

        boolean hayPrestados = false;
        System.out.println("\n--- LIBROS PRESTADOS ACTUALMENTE ---");
        while (resultSet.next()) {
            hayPrestados = true;
            System.out.println("ISBN: " + resultSet.getString("isbn") +
                               ", Título: " + resultSet.getString("titulo") +
                               ", Autor: " + resultSet.getString("nombre_autor") +
                               ", Socio: " + resultSet.getString("nombre_socio") + " " + resultSet.getString("apellido_socio") +
                               ", Fecha préstamo: " + resultSet.getDate("fecha_prestamo") +
                               ", Fecha prevista devolución: " + resultSet.getDate("fecha_devolucion_prevista"));
        }

        if (!hayPrestados) {
            System.out.println("No hay libros prestados actualmente.");
        }

    } catch (SQLException e) {
        System.out.println("Error al listar libros prestados:");
        e.printStackTrace();
    }
}

}
