package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import modelo.Funcionario;

public class FuncionarioDAO {

    // 1. CREATE - Registrar Funcionario (Lanza excepción si hay error)
    public boolean registrar(Funcionario func) throws Exception {
        String sql = "INSERT INTO funcionarios (documento, nombres, apellidos, id_departamento, salario) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, func.getDocumento());
            ps.setString(2, func.getNombres());
            ps.setString(3, func.getApellidos());
            ps.setInt(4, func.getIdDepartamento());
            ps.setDouble(5, func.getSalario());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new Exception("Error al registrar funcionario en BD: " + e.getMessage());
        }
    }

    // 2. READ - Listar todos los funcionarios
    public List<Funcionario> listar() throws Exception {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT * FROM funcionarios";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setIdFuncionario(rs.getInt("id_funcionario"));
                f.setDocumento(rs.getString("documento"));
                f.setNombres(rs.getString("nombres"));
                f.setApellidos(rs.getString("apellidos"));
                f.setIdDepartamento(rs.getInt("id_departamento")); // Aquí está la relación 1:N
                f.setSalario(rs.getDouble("salario"));
                lista.add(f);
            }
        } catch (SQLException e) {
            throw new Exception("Error al consultar funcionarios: " + e.getMessage());
        }
        return lista;
    }

    // 3. UPDATE - Modificar datos de un funcionario buscando por documento
    public boolean modificar(Funcionario func) throws Exception {
        String sql = "UPDATE funcionarios SET nombres=?, apellidos=?, id_departamento=?, salario=? WHERE documento=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, func.getNombres());
            ps.setString(2, func.getApellidos());
            ps.setInt(3, func.getIdDepartamento());
            ps.setDouble(4, func.getSalario());
            ps.setString(5, func.getDocumento());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new Exception("Error al modificar funcionario: " + e.getMessage());
        }
    }

    // 4. DELETE - Eliminar un funcionario por su documento
    public boolean eliminar(String documento) throws Exception {
        String sql = "DELETE FROM funcionarios WHERE documento=?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, documento);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new Exception("Error al eliminar funcionario: " + e.getMessage());
        }
    }
}