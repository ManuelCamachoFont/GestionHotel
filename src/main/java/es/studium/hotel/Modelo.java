package es.studium.hotel;

import java.sql.SQLException;
import java.util.List;

public class Modelo {

	private static final String LETRAS_DNI = "TRWAGMYFPDXBNJZSQVHLCKE";
	private static final String PATRON_EMAIL = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
	private static final String PATRON_DNI = "^\\d{8}[A-Z]$";

	private DAOCliente daoCliente;

	public Modelo() {
		this.daoCliente = new DAOCliente();
	}

	public boolean registrarCliente(Cliente cliente) throws SQLException {
		return daoCliente.registrarCliente(cliente);
	}

	public List<Cliente> obtenerClientes() throws SQLException {
		return daoCliente.obtenerClientes();
	}

	public boolean modificarCliente(Cliente cliente) throws SQLException {
		return daoCliente.modificarCliente(cliente);
	}

	public boolean eliminarCliente(Cliente cliente) throws SQLException {
		return daoCliente.eliminarCliente(cliente);
	}

	public boolean hayCamposVacios(Cliente cliente) {
		return cliente.getNombre().isBlank()
			|| cliente.getApellidos().isBlank()
			|| cliente.getEmail().isBlank()
			|| cliente.getDni().isBlank()
			|| cliente.getClave().isBlank();
	}

	public boolean validarEmail(String email) {
		return email.matches(PATRON_EMAIL);
	}

	public boolean validarDni(String dni) {
		if (!dni.matches(PATRON_DNI)) {
			return false;
		}
		int numero = Integer.parseInt(dni.substring(0, 8));
		char letraCorrecta = LETRAS_DNI.charAt(numero % 23);
		return dni.charAt(8) == letraCorrecta;
	}
}
