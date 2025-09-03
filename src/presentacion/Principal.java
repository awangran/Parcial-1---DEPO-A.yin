package presentacion;

import logica.DatosException;
import logica.Mujer;

public class Principal {
	
	public Principal() {
		
		//inicializando una instancia de la clase mujer
		Mujer alex = new Mujer(40, 140, 16);
		try {
			float alextmb = alex.calcularTMB(alex);
			
			System.out.print("El TMB de la persona " + alex + "es: " + alextmb);
			
		} catch (DatosException e) {
			e.printStackTrace();
		}
		
		
	};
	
	public static void main(String[] args) {
		new Principal();
	};
}
