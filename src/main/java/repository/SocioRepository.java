package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;
import java.util.List;
import java.util.ArrayList;

import model.Socios;
import db.Conexion;

public class SocioRepository {

    public void insertarSocio(Socios socio) {
        String sql = "INSERT INTO socios (nombre, apellido, dni, telefono) VALUES (?, ?, ?, ?)";

        try (Connection connection = Conexion.getConnection()) {

            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, socio.getNombre());
            preparedStatement.setString(2, socio.getApellido());
            preparedStatement.setString(3, socio.getDni());
            preparedStatement.setInt(4, socio.getTelefono());

            preparedStatement.executeUpdate();
            preparedStatement.close();

            System.out.println("Socio insertado con éxito.");

        } catch (SQLException e) {
            System.out.println("Error al insertar socio:");
            e.printStackTrace();
        }
    }

    public List<Socios> listarSocios() {
        List<Socios> lista = new ArrayList<>();
        String sql = "SELECT * FROM socios";

        try (Connection connection = Conexion.getConnection();
                Statement statement = connection.createStatement();
                ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                Socios socio = new Socios(resultSet.getLong("id"),
                        resultSet.getString("nombre"),
                        resultSet.getString("apellido"),
                        resultSet.getString("dni"),
                        resultSet.getInt("telefono"));
                lista.add(socio);
            }

        } catch (SQLException e) {
            System.out.println("Error al listar socios:");
            e.printStackTrace();
        }

        return lista;
    }

    public Socios buscarSocio(long id) {
        String sql = "SELECT * FROM socios WHERE id = ?";
        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Socios socio = new Socios(
                        resultSet.getLong("id"),
                        resultSet.getString("nombre"),
                        resultSet.getString("apellido"),
                        resultSet.getString("dni"),
                        resultSet.getInt("telefono"));
                resultSet.close();
                return socio;
            }

            resultSet.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public Socios buscarPorDNI(String dni) {
        String sql = "SELECT * FROM socios WHERE dni = ?";

        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, dni);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Socios socio = new Socios(resultSet.getLong("id"),
                        resultSet.getString("nombre"),
                        resultSet.getString("apellido"),
                        resultSet.getString("dni"),
                        resultSet.getInt("telefono"));
                resultSet.close();
                return socio;
            }

            resultSet.close();

        } catch (SQLException e) {
            System.out.println("Error al buscar socio por DNI:");
            e.printStackTrace();
        }

        return null;
    }

    public void actualizarSocio(Socios socio) {
        String sql = "UPDATE socios SET nombre = ?, apellido = ?, dni = ?, telefono = ? WHERE id = ?";

        try (Connection connection = Conexion.getConnection();
                PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, socio.getNombre());
            preparedStatement.setString(2, socio.getApellido());
            preparedStatement.setString(3, socio.getDni());
            preparedStatement.setInt(4, socio.getTelefono());
            preparedStatement.setLong(5, socio.getId());

            int filas = preparedStatement.executeUpdate();
            if (filas > 0) {
                System.out.println("Socio actualizado correctamente.");
            } else {
                System.out.println("No se encontró el socio para actualizar.");
            }

        } catch (SQLException e) {
            System.out.println("Error al actualizar socio:");
            e.printStackTrace();
        }
    }

    public void eliminarSocio(Long id) {
        String sqlVerPrestamos = "SELECT COUNT(*) AS total FROM prestamos WHERE socio_id = ? AND estado = 'PRESTADO'";
        String sqlEliminar = "DELETE FROM socios WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {

            PreparedStatement preparedStatementVer = connection.prepareStatement(sqlVerPrestamos);
            preparedStatementVer.setLong(1, id);
            ResultSet resultSet = preparedStatementVer.executeQuery();

            int totalPrestamos = 0;
            if (resultSet.next())
                totalPrestamos = resultSet.getInt("total");

            resultSet.close();
            preparedStatementVer.close();

            if (totalPrestamos > 0) {
                System.out.println("No se puede eliminar el socio, tiene préstamos pendientes.");
                return;
            }

            PreparedStatement preparedStatementEliminar = connection.prepareStatement(sqlEliminar);
            preparedStatementEliminar.setLong(1, id);
            int filas = preparedStatementEliminar.executeUpdate();
            preparedStatementEliminar.close();

            if (filas > 0) {
                System.out.println("Socio eliminado correctamente.");
            } else {
                System.out.println("No se encontró el socio para eliminar.");
            }

        } catch (SQLException e) {
            System.out.println("Error al eliminar socio:");
            e.printStackTrace();
        }
    }
}
