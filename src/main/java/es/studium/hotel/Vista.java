package es.studium.hotel;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.net.URL;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class Vista {

	public static final String HOME = "HOME";
	public static final String REGISTRO = "REGISTRO";
	public static final String CONSULTA = "CONSULTA";

	private static final Color AZUL = new Color(15, 32, 66);
	private static final Color AZUL_OSCURO = new Color(9, 20, 44);
	private static final Color AZUL_CLARO = new Color(32, 58, 104);
	private static final Color DORADO = new Color(212, 175, 55);
	private static final Color BLANCO = Color.WHITE;

	private JFrame ventana = new JFrame("Hotel MCF - Administración");
	private CardLayout paneles = new CardLayout();
	private JPanel panelPrincipal = new JPanel(paneles);

	private JButton btnRegistrar = crearBoton("Registrar Cliente", "registrar.png");
	private JButton btnConsultar = crearBoton("Consultar Clientes", "consultar.png");

	private JLabel lblTituloRegistro = crearTitulo("Registrar cliente", 24);
	private JLabel lblModificando = new JLabel();
	private JTextField txtNombre = new JTextField(20);
	private JTextField txtApellidos = new JTextField(20);
	private JTextField txtEmail = new JTextField(20);
	private JTextField txtDni = new JTextField(20);
	private JTextField txtClave = new JTextField(20);
	private JButton btnGuardar = crearBoton("Registrar", "guardar.png");
	private JButton btnVolverRegistro = crearBoton("Volver", "volver.png");

	private JPanel panelLista = new JPanel();
	private JButton btnVolverConsulta = crearBoton("Volver", "volver.png");

	public Vista() {
		panelPrincipal.add(crearPanelHome(), HOME);
		panelPrincipal.add(crearPanelRegistro(), REGISTRO);
		panelPrincipal.add(crearPanelConsulta(), CONSULTA);

		ventana.add(panelPrincipal);
		ventana.setSize(900, 550);
		ventana.setResizable(false);
		ventana.setLocationRelativeTo(null);
		ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		ImageIcon icono = cargarImagen("logo.png", 64, 64);
		if (icono != null) {
			ventana.setIconImage(icono.getImage());
		}

		mostrarPanel(HOME);
		ventana.setVisible(true);
	}

	private JLabel crearPanelHome() {
		JLabel panel = new JLabel(cargarImagen("fondo.jpg", 900, 550));
		panel.setOpaque(true);
		panel.setBackground(AZUL);
		panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

		JLabel lblLogo = new JLabel(cargarImagen("logo.png", 130, 130));
		lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);

		JLabel lblBienvenida = crearTitulo("Bienvenido al panel de administración del Hotel MCF", 28);
		lblBienvenida.setAlignmentX(Component.CENTER_ALIGNMENT);

		JLabel lblInstrucciones = new JLabel("Seleccione una de las opciones para comenzar a trabajar con la base de datos");
		lblInstrucciones.setFont(new Font("SansSerif", Font.PLAIN, 16));
		lblInstrucciones.setForeground(BLANCO);
		lblInstrucciones.setAlignmentX(Component.CENTER_ALIGNMENT);

		JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
		botones.setOpaque(false);
		botones.add(btnRegistrar);
		botones.add(btnConsultar);
		botones.setAlignmentX(Component.CENTER_ALIGNMENT);
		botones.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

		panel.add(Box.createVerticalGlue());
		panel.add(lblLogo);
		panel.add(Box.createVerticalStrut(20));
		panel.add(lblBienvenida);
		panel.add(Box.createVerticalStrut(15));
		panel.add(lblInstrucciones);
		panel.add(Box.createVerticalStrut(40));
		panel.add(botones);
		panel.add(Box.createVerticalGlue());
		return panel;
	}

	private JPanel crearPanelRegistro() {
		JPanel panel = crearPanelFondo();
		panel.setLayout(new BorderLayout(0, 20));

		JPanel cabecera = new JPanel();
		cabecera.setOpaque(false);
		cabecera.setLayout(new BoxLayout(cabecera, BoxLayout.Y_AXIS));
		lblTituloRegistro.setAlignmentX(Component.CENTER_ALIGNMENT);
		lblModificando.setFont(new Font("SansSerif", Font.ITALIC, 15));
		lblModificando.setForeground(BLANCO);
		lblModificando.setAlignmentX(Component.CENTER_ALIGNMENT);
		cabecera.add(lblTituloRegistro);
		cabecera.add(Box.createVerticalStrut(10));
		cabecera.add(lblModificando);

		JPanel formulario = new JPanel(new GridLayout(5, 2, 15, 15));
		formulario.setOpaque(false);
		formulario.add(crearEtiqueta("Nombre:"));
		formulario.add(txtNombre);
		formulario.add(crearEtiqueta("Apellidos:"));
		formulario.add(txtApellidos);
		formulario.add(crearEtiqueta("Email:"));
		formulario.add(txtEmail);
		formulario.add(crearEtiqueta("DNI:"));
		formulario.add(txtDni);
		formulario.add(crearEtiqueta("Clave:"));
		formulario.add(txtClave);

		JPanel centro = new JPanel(new GridBagLayout());
		centro.setOpaque(false);
		centro.add(formulario);

		JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 0));
		botones.setOpaque(false);
		botones.add(btnGuardar);
		botones.add(btnVolverRegistro);

		panel.add(cabecera, BorderLayout.NORTH);
		panel.add(centro, BorderLayout.CENTER);
		panel.add(botones, BorderLayout.SOUTH);
		return ponerCabecera(panel);
	}

	private JPanel crearPanelConsulta() {
		JPanel panel = crearPanelFondo();
		panel.setLayout(new BorderLayout(0, 20));

		panelLista.setLayout(new BoxLayout(panelLista, BoxLayout.Y_AXIS));
		panelLista.setBackground(AZUL);

		JScrollPane scroll = new JScrollPane(panelLista);
		scroll.setBorder(BorderFactory.createLineBorder(DORADO));
		scroll.getViewport().setBackground(AZUL);
		scroll.getVerticalScrollBar().setUnitIncrement(16);

		JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER));
		botones.setOpaque(false);
		botones.add(btnVolverConsulta);

		panel.add(crearTitulo("Clientes registrados", 24), BorderLayout.NORTH);
		panel.add(scroll, BorderLayout.CENTER);
		panel.add(botones, BorderLayout.SOUTH);
		return ponerCabecera(panel);
	}

	private JPanel ponerCabecera(JPanel contenido) {
		JLabel lblLogo = new JLabel(cargarImagen("logo.png", 40, 40));

		JLabel lblNombre = new JLabel("Hotel MCF");
		lblNombre.setFont(new Font("Serif", Font.BOLD, 22));
		lblNombre.setForeground(DORADO);

		JLabel lblSeccion = new JLabel("|  Panel de administración");
		lblSeccion.setFont(new Font("SansSerif", Font.PLAIN, 14));
		lblSeccion.setForeground(BLANCO);

		JPanel cabecera = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 8));
		cabecera.setBackground(AZUL_OSCURO);
		cabecera.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, DORADO));
		cabecera.add(lblLogo);
		cabecera.add(lblNombre);
		cabecera.add(lblSeccion);

		JPanel panel = new JPanel(new BorderLayout());
		panel.add(cabecera, BorderLayout.NORTH);
		panel.add(contenido, BorderLayout.CENTER);
		return panel;
	}

	public void cargarClientes(List<Cliente> clientes, ActionListener listener) {
		panelLista.removeAll();

		if (clientes.isEmpty()) {
			JLabel lblVacio = new JLabel("No hay clientes registrados");
			lblVacio.setForeground(BLANCO);
			lblVacio.setFont(new Font("SansSerif", Font.ITALIC, 15));
			lblVacio.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
			panelLista.add(lblVacio);
		}

		for (Cliente cliente : clientes) {
			JPanel fila = new JPanel(new BorderLayout(10, 0));
			fila.setBackground(AZUL_CLARO);
			fila.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
			fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));

			JLabel lblDatos = new JLabel("<html><b>" + cliente.getIdCliente() + " - " + cliente.getNombre() + " "
					+ cliente.getApellidos() + "</b><br>" + cliente.getEmail() + " | DNI: " + cliente.getDni()
					+ " | Clave: " + cliente.getClave() + "</html>");
			lblDatos.setForeground(BLANCO);

			JButton btnModificar = crearBoton("Modificar", "modificar.png");
			btnModificar.setActionCommand("MODIFICAR_" + cliente.getIdCliente());
			btnModificar.addActionListener(listener);

			JButton btnEliminar = crearBoton("Eliminar", "eliminar.png");
			btnEliminar.setActionCommand("ELIMINAR_" + cliente.getIdCliente());
			btnEliminar.addActionListener(listener);

			JPanel botones = new JPanel(new GridBagLayout());
			botones.setOpaque(false);
			botones.add(btnModificar);
			botones.add(Box.createHorizontalStrut(10));
			botones.add(btnEliminar);

			fila.add(lblDatos, BorderLayout.CENTER);
			fila.add(botones, BorderLayout.EAST);

			panelLista.add(fila);
			panelLista.add(Box.createVerticalStrut(5));
		}

		panelLista.revalidate();
		panelLista.repaint();
	}

	public void prepararAlta() {
		lblTituloRegistro.setText("Registrar cliente");
		lblModificando.setVisible(false);
		btnGuardar.setText("Registrar");
		limpiarFormulario();
	}

	public void prepararModificacion(Cliente cliente) {
		lblTituloRegistro.setText("Modificar cliente");
		lblModificando.setText("Modificando cliente: " + cliente.getIdCliente() + " - "
				+ cliente.getNombre() + " " + cliente.getApellidos());
		lblModificando.setVisible(true);
		btnGuardar.setText("Guardar cambios");
		txtNombre.setText(cliente.getNombre());
		txtApellidos.setText(cliente.getApellidos());
		txtEmail.setText(cliente.getEmail());
		txtDni.setText(cliente.getDni());
		txtClave.setText(cliente.getClave());
	}

	public void limpiarFormulario() {
		txtNombre.setText("");
		txtApellidos.setText("");
		txtEmail.setText("");
		txtDni.setText("");
		txtClave.setText("");
	}

	public Cliente getClienteFormulario() {
		return new Cliente(
			0,
			txtNombre.getText().trim(),
			txtApellidos.getText().trim(),
			txtEmail.getText().trim(),
			txtDni.getText().trim(),
			txtClave.getText().trim()
		);
	}

	public void mostrarPanel(String nombre) {
		paneles.show(panelPrincipal, nombre);
	}

	private JPanel crearPanelFondo() {
		JPanel panel = new JPanel();
		panel.setBackground(AZUL);
		panel.setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));
		return panel;
	}

	private JLabel crearTitulo(String texto, int tamano) {
		JLabel titulo = new JLabel(texto, SwingConstants.CENTER);
		titulo.setFont(new Font("Serif", Font.BOLD, tamano));
		titulo.setForeground(DORADO);
		return titulo;
	}

	private JLabel crearEtiqueta(String texto) {
		JLabel etiqueta = new JLabel(texto, SwingConstants.RIGHT);
		etiqueta.setFont(new Font("SansSerif", Font.BOLD, 15));
		etiqueta.setForeground(BLANCO);
		return etiqueta;
	}

	private JButton crearBoton(String texto, String icono) {
		JButton boton = new JButton(texto);
		boton.setIcon(cargarImagen(icono, 20, 20));
		boton.setIconTextGap(8);
		boton.setBackground(DORADO);
		boton.setForeground(AZUL);
		boton.setFont(new Font("SansSerif", Font.BOLD, 14));
		boton.setFocusPainted(false);
		boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		return boton;
	}

	private ImageIcon cargarImagen(String nombre, int ancho, int alto) {
		URL ruta = getClass().getResource("/imagenes/" + nombre);
		if (ruta == null) {
			return null;
		}
		Image imagen = new ImageIcon(ruta).getImage().getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
		return new ImageIcon(imagen);
	}

	public JFrame getVentana() {
		return ventana;
	}

	public JButton getBtnRegistrar() {
		return btnRegistrar;
	}

	public JButton getBtnConsultar() {
		return btnConsultar;
	}

	public JButton getBtnGuardar() {
		return btnGuardar;
	}

	public JButton getBtnVolverRegistro() {
		return btnVolverRegistro;
	}

	public JButton getBtnVolverConsulta() {
		return btnVolverConsulta;
	}
}
