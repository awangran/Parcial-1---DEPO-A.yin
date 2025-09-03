package logica;

public class DatosException extends Exception {
	
	public DatosException(String dato) {
		
		super("El valor de " + dato + " no se encuentra en el rango aceptado.");
	}

}
