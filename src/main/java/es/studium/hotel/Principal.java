package es.studium.hotel;

public class Principal {

	public static void main(String[] args) {
		try {

			Modelo modelo = new Modelo();
			Vista vista = new Vista();
			new Controlador(modelo, vista);
			Utilidades.guardarLog("INFO", Utilidades.formatearTexto(
					"INFO",
					Principal.class.getSimpleName(),
					null,
					"Inicio de la aplicación"
					));
		}
		catch (Exception e) {
			Utilidades.guardarLog("ERROR", Utilidades.formatearTexto(
					"ERROR",
					Principal.class.getSimpleName(),
					null,
					"Fallo al iniciar la aplicación: " + e.getMessage()
					));
			Dialogo.mostrarError(null, "Error", "No se pudo iniciar la aplicación: " + e.getMessage());
		}
	}
}
