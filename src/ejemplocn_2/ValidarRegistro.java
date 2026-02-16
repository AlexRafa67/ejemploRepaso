package ejemplocn_2;

import java.util.regex.Pattern;

public class ValidarRegistro {
	public static void main(String[] args) {
		System.out.println(ValidarDatos("19", "12345678B", "Española"));
	}

	public static Boolean ValidarDatos(String EdadStr, String DNI, String Nacionalidad) {
		int Edad = 0;
		Boolean valido = true;
		try {
			Edad = Integer.parseInt(EdadStr);
		} catch (Exception e) {
			valido = false;
		}
		Pattern patron = Pattern.compile("[0-9]{8}[A‐Za‐z]");
		if ((Edad < 18) || (Edad > 65)) {
			valido = false;
		}
		if (!patron.matcher(DNI).matches()) {
			valido = false;
		}
		if (Nacionalidad.compareTo("Española") != 0) {
			valido = false;
		}
		return valido;
	}
}