package presentacion;

import logica.DatosException;
import logica.Hombre;
import logica.Mujer;

public class Principal {
	
	public Principal() {
		
		//inicializando una instancia de la clase mujer
		Mujer alex = new Mujer(10, 140, 16);
		Hombre steve = new Hombre(110, 195, 16);
		Mujer eve =  new Mujer(50, 40, 16);
		
		try {
			float alextmb = alex.calcularTMB(alex);
			
			float stevetmb = steve.calcularTMB(steve);
			
			System.out.println("El TMB de la persona alex es: " + alextmb);
			System.out.println("El TMB de la persona steve es: " + stevetmb);
			
			//probando el error de altura
			float evetmb = eve.calcularTMB(eve);
			System.out.println("El TMB de la persona eve es: " + evetmb);
			
		} catch (DatosException e) {
			e.printStackTrace();
		}
		
		
	};
	
	public static void main(String[] args) {
		new Principal();
	};
}
