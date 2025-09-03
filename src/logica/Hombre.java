package logica;

public class Hombre extends Genero{

	public Hombre(float peso, float altura, int edad) {
		super(peso, altura, edad);
	}

	@Override
	public float calcularTMB(float peso, float altura, int edad) {
		float tmb = 0;
		
		if (condiciones(peso, altura, edad)) {
			tmb =  (float) (447.593 + (9.247 * peso) + (3.098 * altura) - (4.33 * edad));
			
		}
		
		return tmb;
	}

	@Override

	public boolean condiciones(float peso, float altura, int edad) {
		return false;
	}

}
