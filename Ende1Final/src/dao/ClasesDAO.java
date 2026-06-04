package dao;

import model.Clases;

import java.sql.*;
import java.util.ArrayList;

public class ClasesDAO {

    // =========================
    // OBTENER TODAS LAS CLASES
    // =========================
    public ArrayList<Clases> obtenerClases() {

        ArrayList<Clases> lista = new ArrayList<>();

        String sql = "SELECT idClase, nombre, instructor, horario FROM clases";

        try (Connection con = DbConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Clases clase = new Clases();

                clase.setIdClase(rs.getInt("idClase"));
                clase.setNombre(rs.getString("nombre"));
                clase.setInstructor(rs.getString("instructor"));
                clase.setHorario(rs.getString("horario"));

                lista.add(clase);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    // =========================
    // INSERTAR CLASE
    // =========================
    public void insertarClase(Clases c) {

        String sql = "INSERT INTO clases (nombre, instructor, horario) VALUES (?, ?, ?)";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getInstructor());
            ps.setString(3, c.getHorario());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // =========================
    // ACTUALIZAR CLASE
    // =========================
    public void actualizarClase(Clases c) {

        String sql = "UPDATE clases SET nombre=?, instructor=?, horario=? WHERE idClase=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, c.getNombre());
            ps.setString(2, c.getInstructor());
            ps.setString(3, c.getHorario());
            ps.setInt(4, c.getIdClase());

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    } 
	 // =========================
	 // ELIMINAR CLASE
	 // =========================
	 public void eliminarClase(int idClase) {
	
	     String sql = "DELETE FROM clases WHERE idClase = ?";
	
	     try (Connection con = DbConnection.getConnection();
	          PreparedStatement ps = con.prepareStatement(sql)) {
	
	         ps.setInt(1, idClase);
	
	         ps.executeUpdate();
	
	     } catch (SQLException e) {
	         e.printStackTrace();
	     }
	 }
}

