package es.studium.hotel;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

	private static final String URL = "jdbc:mysql://localhost/hotelMCF";
	private static final String USUARIO = "adminHotelMCF";
	private static final String CLAVE = "Studium2025";

	private static Connection connection;

	public static Connection conectarBD() throws SQLException {
		try {
			if (connection == null || connection.isClosed()) {
				connection = DriverManager.getConnection(URL, USUARIO, CLAVE);
			}
			return connection;
		} catch (SQLException e) {
			String mensajeLog = Utilidades.formatearTexto(
				"ERROR",
				Database.class.getSimpleName(),
				null,
				"Fallo al conectar con la BD: " + e.getMessage()
			);
			Utilidades.guardarLog("ERROR", mensajeLog);
			throw e;
		}
	}

	public static void desconectarBD() throws SQLException {
		if (connection != null && !connection.isClosed()) {
			connection.close();
		}
	}
}
