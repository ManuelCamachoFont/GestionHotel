package es.studium.hotel;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Controlador implements ActionListener {

	private Modelo m;
	private Vista v;
	private List<Cliente> clientes = new ArrayList<>();
	private Cliente clienteEnEdicion = null;

	public Controlador(Modelo modelo, Vista vista) {
		this.v = vista;
		this.m = modelo;

		v.getBtnRegistrar().addActionListener(this);
		v.getBtnConsultar().addActionListener(this);
		v.getBtnGuardar().addActionListener(this);
		v.getBtnVolverRegistro().addActionListener(this);
		v.getBtnVolverConsulta().addActionListener(this);

		v.getVentana().addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosing(WindowEvent e) {
				cerrarAplicacion();
			}
		});
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		Object origen = e.getSource();
		String comando = e.getActionCommand();

		if (origen == v.getBtnRegistrar()) {
			clienteEnEdicion = null;
			v.prepararAlta();
			v.mostrarPanel(Vista.REGISTRO);
		} else if (origen == v.getBtnConsultar()) {
			consultarClientes();
		} else if (origen == v.getBtnGuardar()) {
			guardarCliente();
		} else if (origen == v.getBtnVolverRegistro()) {
			if (clienteEnEdicion != null) {
				clienteEnEdicion = null;
				v.mostrarPanel(Vista.CONSULTA);
			} else {
				v.mostrarPanel(Vista.HOME);
			}
		} else if (origen == v.getBtnVolverConsulta()) {
			v.mostrarPanel(Vista.HOME);
		} else if (comando.startsWith("MODIFICAR_")) {
			Cliente cliente = buscarCliente(obtenerId(comando));
			if (cliente != null) {
				clienteEnEdicion = cliente;
				v.prepararModificacion(cliente);
				v.mostrarPanel(Vista.REGISTRO);
			}
		} else if (comando.startsWith("ELIMINAR_")) {
			Cliente cliente = buscarCliente(obtenerId(comando));
			if (cliente != null) {
				eliminarCliente(cliente);
			}
		}
	}

	private void consultarClientes() {
		try {
			clientes = m.obtenerClientes();
			v.cargarClientes(clientes, this);
			registrarLog("INFO", null, "Consulta de clientes: " + clientes.size() + " resultados");
			v.mostrarPanel(Vista.CONSULTA);
		} catch (SQLException e) {
			mostrarErrorBD("consultar los clientes", null, e);
		}
	}

	private void guardarCliente() {
		Cliente cliente = v.getClienteFormulario();
		cliente.setDni(cliente.getDni().toUpperCase());

		if (m.hayCamposVacios(cliente)) {
			Dialogo.mostrarError(v.getVentana(), "Datos incompletos", "Todos los campos son obligatorios.");
			return;
		}
		if (!m.validarEmail(cliente.getEmail())) {
			Dialogo.mostrarError(v.getVentana(), "Email no válido", "El email no tiene un formato válido.\nEjemplo: nombre@dominio.es");
			return;
		}
		if (!m.validarDni(cliente.getDni())) {
			Dialogo.mostrarError(v.getVentana(), "DNI no válido", "El DNI debe tener 8 números y la letra correcta.\nEjemplo: 12345678Z");
			return;
		}

		if (clienteEnEdicion == null) {
			registrarCliente(cliente);
		} else {
			cliente.setIdCliente(clienteEnEdicion.getIdCliente());
			modificarCliente(cliente);
		}
	}

	private void registrarCliente(Cliente cliente) {
		boolean confirmado = Dialogo.confirmar(v.getVentana(), "Confirmar registro",
				"¿Desea registrar al cliente " + cliente.getNombre() + " " + cliente.getApellidos() + "?");
		if (!confirmado) {
			return;
		}
		try {
			if (m.registrarCliente(cliente)) {
				registrarLog("INFO", cliente, "Alta del cliente " + cliente.getNombre() + " " + cliente.getApellidos());
				Dialogo.mostrarInfo(v.getVentana(), "Cliente registrado", "El cliente se ha registrado correctamente.");
				v.limpiarFormulario();
			} else {
				Dialogo.mostrarError(v.getVentana(), "Error", "No se ha podido registrar el cliente.");
			}
		} catch (SQLException e) {
			mostrarErrorBD("registrar el cliente", cliente, e);
		}
	}

	private void modificarCliente(Cliente cliente) {
		boolean confirmado = Dialogo.confirmar(v.getVentana(), "Confirmar modificación",
				"¿Desea guardar los cambios del cliente " + cliente.getIdCliente() + " - "
				+ clienteEnEdicion.getNombre() + " " + clienteEnEdicion.getApellidos() + "?");
		if (!confirmado) {
			return;
		}
		try {
			if (m.modificarCliente(cliente)) {
				registrarLog("INFO", cliente, "Modificación del cliente " + cliente.getIdCliente());
				Dialogo.mostrarInfo(v.getVentana(), "Cliente modificado", "Los cambios se han guardado correctamente.");
				clienteEnEdicion = null;
				consultarClientes();
			} else {
				Dialogo.mostrarError(v.getVentana(), "Error", "No se ha encontrado el cliente en la base de datos.");
			}
		} catch (SQLException e) {
			mostrarErrorBD("modificar el cliente", cliente, e);
		}
	}

	private void eliminarCliente(Cliente cliente) {
		boolean confirmado = Dialogo.confirmar(v.getVentana(), "Confirmar baja",
				"¿Desea eliminar al cliente " + cliente.getIdCliente() + " - " + cliente.getNombre() + " "
				+ cliente.getApellidos() + " (DNI " + cliente.getDni() + ")?\nEsta acción no se puede deshacer.");
		if (!confirmado) {
			return;
		}
		try {
			if (m.eliminarCliente(cliente)) {
				registrarLog("INFO", cliente, "Baja del cliente " + cliente.getIdCliente());
				Dialogo.mostrarInfo(v.getVentana(), "Cliente eliminado", "El cliente se ha eliminado correctamente.");
			} else {
				Dialogo.mostrarError(v.getVentana(), "Error", "No se ha encontrado el cliente en la base de datos.");
			}
			consultarClientes();
		} catch (SQLException e) {
			mostrarErrorBD("eliminar el cliente", cliente, e);
		}
	}

	private void cerrarAplicacion() {
		try {
			Database.desconectarBD();
		} catch (SQLException e) {
			registrarLog("ERROR", null, "Error al desconectar la BD: " + e.getMessage());
		}
		registrarLog("INFO", null, "Cierre de la aplicación");
	}

	private Cliente buscarCliente(int idCliente) {
		for (Cliente cliente : clientes) {
			if (cliente.getIdCliente() == idCliente) {
				return cliente;
			}
		}
		return null;
	}

	private int obtenerId(String comando) {
		return Integer.parseInt(comando.split("_")[1]);
	}

	private void mostrarErrorBD(String accion, Cliente cliente, SQLException e) {
		registrarLog("ERROR", cliente, "Error al " + accion + ": " + e.getMessage());
		Dialogo.mostrarError(v.getVentana(), "Error de base de datos", "No se ha podido " + accion + ".\n" + e.getMessage());
	}

	private void registrarLog(String nivel, Cliente cliente, String texto) {
		Utilidades.guardarLog(nivel, Utilidades.formatearTexto(nivel, Controlador.class.getSimpleName(), cliente, texto));
	}
}
