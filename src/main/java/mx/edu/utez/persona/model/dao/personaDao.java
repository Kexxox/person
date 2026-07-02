package mx.edu.utez.persona.model.dao;

import mx.edu.utez.persona.model.persona;
import mx.edu.utez.persona.utils.SQLConnector;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class personaDao implements dao <persona, Integer> {
    @Override
    public boolean create(persona entidad) {
        String sql = "INSERT INTO (NOMRE,APELLIDO,EDAD,MATRICULA,CORREOELECTRONICO,SEXO) VALUES(?, ?, ?, ?, ?, ?)";
        try (Connection con = SQLConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, entidad.getNombre());
            ps.setString(2, entidad.getApellidos());
            ps.setInt(3, entidad.getEdad());
            ps.setString(4, entidad.getMatricula());
            ps.setString(5, entidad.getCorreoElectronico());
            ps.setString(6, entidad.getSexo());


            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public List<persona> getAll() {
        List<persona> datos = new ArrayList<>();
        try (Connection con = SQLConnector.getConnection();
             PreparedStatement ps = con.prepareStatement("SELECT * FROM PERSONA");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                persona p = new persona();
                p.setId(rs.getInt("id"));
                p.setNombre(rs.getString("nombre"));
                p.setApellidos(rs.getString("apellidos"));
                p.setEdad(rs.getInt("edad"));
                p.setCorreoElectronico(rs.getString("correoelectronico"));
                p.setMatricula(rs.getString("matricula"));
                p.setSexo(rs.getString("sexo"));
                datos.add(p);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return datos;
    }

    @Override
    public persona getById(Integer id) {
        String sql = "SELECT * FROM PERSONA WHERE id = ?";
        try (Connection con = SQLConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    persona p = new persona();
                    p.setId(rs.getInt("id"));
                    p.setNombre(rs.getString("nombre"));
                    p.setApellidos(rs.getString("apellidos"));
                    p.setEdad(rs.getInt("edad"));
                    p.setMatricula(rs.getString("correoelectronico"));
                    p.setCorreoElectronico(rs.getString("matricula"));
                    p.setSexo(rs.getString("sexo"));
                    return p;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public boolean update(persona entidad) {
        String sql = "UPDATE persona SET NOMRE = ?, APELLIDO = ?, EDAD = ?, MATRICULA = ?, CORREOELECTRONICO = ?, SEXO = ? WHERE id = ?";
        try (Connection con = SQLConnector.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, entidad.getNombre());
            ps.setString(2, entidad.getApellidos());
            ps.setInt(3, entidad.getEdad());
            ps.setString(4, entidad.getMatricula());
            ps.setString(5, entidad.getCorreoElectronico());
            ps.setString(6, entidad.getSexo());
            ps.setInt(7, entidad.getId());

            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Integer id) {
        return false;
    }
}