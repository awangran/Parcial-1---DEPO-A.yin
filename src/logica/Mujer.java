package logica;

public class Mujer extends Genero{

	public Mujer(float peso, float altura, int edad) {
		super(peso, altura, edad);	
		
	}
	
	

	@Override
	public float calcularTMB(float peso, float altura, int edad) {
		float tmb = 0;
		
		if (condiciones(peso, altura, edad)) {
			tmb =  (float) (88.362 + (13.397 * peso) + (4.799 * altura) - (5.677 * edad));
			
		}
		
		return tmb;
	}

	@Override
	public boolean condiciones(float peso, float altura, int edad) {
		if (peso < 40 && peso > 80) {
			throw new datos
		}
		return false;
	}
	
	

}
