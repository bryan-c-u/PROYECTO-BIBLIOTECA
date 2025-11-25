package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Autor;

public class AutorRepository {

    public void insertarAutor(Autor autor) {
        String sql = "INSERT INTO autores (nombre, nacionalidad) VALUES (?, ?)";
        try (Connection connection = Conexion.getConnection()) {
            
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, autor.getNombre());
            preparedStatement.setString(2, autor.getNacionalidad());
            
            preparedStatement.executeUpdate();
            preparedStatement.close();
            
            System.out.println("Autor ingresado correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al insertar autor:");
            e.printStackTrace();
        }
    }

    public List<Autor> listarAutores() {
        List<Autor> lista = new ArrayList<>();
        String sql = "SELECT * FROM autores";
        try (Connection connection = Conexion.getConnection()) {
            
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                long id = resultSet.getLong("id");
                String nombre = resultSet.getString("nombre");
                String nacionalidad = resultSet.getString("nacionalidad");

                Autor autor = new Autor(id, nombre, nacionalidad);
                lista.add(autor);
            }

            resultSet.close();
            statement.close();

        } catch (SQLException e) {
            System.out.println("Error al listar autores:");
            e.printStackTrace();
        }

        return lista;
    }

    public Autor buscarAutor(long id) {
        String sql = "SELECT * FROM autores WHERE id = ?";
        Autor autor = null;

        try (Connection connection = Conexion.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setLong(1, id);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                long autorId = resultSet.getLong("id");
                String nombre = resultSet.getString("nombre");
                String nacionalidad = resultSet.getString("nacionalidad");

                autor = new Autor(autorId, nombre, nacionalidad);
            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            System.out.println("Error al buscar autor:");
            e.printStackTrace();
        }

        return autor;
    }

    public void actualizarAutor(Autor autor) {
        String sql = "UPDATE autores SET nombre = ?, nacionalidad = ? WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, autor.getNombre());
            preparedStatement.setString(2, autor.getNacionalidad());
            preparedStatement.setLong(3, autor.getId());

            int filasActualizadas = preparedStatement.executeUpdate();

            if (filasActualizadas > 0) {
                System.out.println("Autor actualizado correctamente.");
            } else {
                System.out.println("No se encontró el autor para actualizar.");
            }

            preparedStatement.close();

        } catch (SQLException e) {
            System.out.println("Error al actualizar autor:");
            e.printStackTrace();
        }
    }

    public void eliminarAutor(long id) {
        String sql = "DELETE FROM autores WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setLong(1, id);

            int filasEliminadas = preparedStatement.executeUpdate();

            if (filasEliminadas > 0) {
                System.out.println("Autor eliminado correctamente.");
            } else {
                System.out.println("No se encontró el autor para eliminar.");
            }

            preparedStatement.close();

        } catch (SQLException e) {
            System.out.println("Error al eliminar autor:");
            e.printStackTrace();
        }
    }

    public List<Autor> filtrarPorNombre(String nombre) {
        List<Autor> lista = new ArrayList<>();
        String sql = "SELECT * FROM autores WHERE nombre LIKE ?";

        try (Connection connection = Conexion.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, "%" + nombre + "%");

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                long id = resultSet.getLong("id");
                String nombreAutor = resultSet.getString("nombre");
                String nacionalidad = resultSet.getString("nacionalidad");

                Autor autor = new Autor(id, nombreAutor, nacionalidad);
                lista.add(autor);
            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            System.out.println("Error al filtrar autores:");
            e.printStackTrace();
        }

        return lista;
    }
}
