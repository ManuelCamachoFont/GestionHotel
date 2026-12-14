package es.studium.hotel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DAOCliente {

	public boolean registrarCliente(Cliente cliente) throws SQLException {
		String sql = "INSERT INTO clienteMCF (nombre, apellidos, email, dni, clave) VALUES (?, ?, ?, ?, ?)";
		Connection conexion = Database.conectarBD();
		try (PreparedStatement pst = conexion.prepareStatement(sql)) {
			pst.setString(1, cliente.getNombre());
			pst.setString(2, cliente.getApellidos());
			pst.setString(3, cliente.getEmail());
			pst.setString(4, cliente.getDni());
			pst.setString(5, cliente.getClave());
			return pst.executeUpdate() > 0;
		}
	}

	public List<Cliente> obtenerClientes() throws SQLException {
		List<Cliente> clientes = new ArrayList<>();
		String sql = "SELECT idCliente, nombre, apellidos, email, dni, clave FROM clienteMCF ORDER BY apellidos, nombre, idCliente";
		Connection conexion = Database.conectarBD();
		try (PreparedStatement pst = conexion.prepareStatement(sql);
			ResultSet rs = pst.executeQuery()) {
			while (rs.next()) {
				Cliente cliente = new Cliente(
					rs.getInt("idCliente"),
					rs.getString("nombre"),
					rs.getString("apellidos"),
					rs.getString("email"),
					rs.getString("dni"),
					rs.getString("clave")
				);
				clientes.add(cliente);
			}
		}
		return clientes;
	}

	public boolean modificarCliente(Cliente cliente) throws SQLException {
		String sql = "UPDATE clienteMCF SET nombre = ?, apellidos = ?, email = ?, dni = ?, clave = ? WHERE idCliente = ?";
		Connection conexion = Database.conectarBD();
		try (PreparedStatement pst = conexion.prepareStatement(sql)) {
			pst.setString(1, cliente.getNombre());
			pst.setString(2, cliente.getApellidos());
			pst.setString(3, cliente.getEmail());
			pst.setString(4, cliente.getDni());
			pst.setString(5, cliente.getClave());
			pst.setInt(6, cliente.getIdCliente());
			return pst.executeUpdate() > 0;
		}
	}

	public boolean eliminarCliente(Cliente cliente) throws SQLException {
		String sql = "DELETE FROM clienteMCF WHERE idCliente = ?";
		Connection conexion = Database.conectarBD();
		try (PreparedStatement pst = conexion.prepareStatement(sql)) {
			pst.setInt(1, cliente.getIdCliente());
			return pst.executeUpdate() > 0;
		}
	}
}
