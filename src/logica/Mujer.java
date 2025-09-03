package logica;

public class Mujer extends Genero{

	public Mujer(float peso, float altura, int edad) {
		super(peso, altura, edad);	
		

	}
	
	

	@Override
	public float calcularTMB(Genero mujer) throws DatosException {
		float tmb = 0;
		
		float peso = mujer.getPeso();
		
		float altura = mujer.getAltura();
		
		int edad = mujer.getEdad();
		
		if (condiciones(peso, altura, edad)) {
			tmb = (float) (88.362 + (13.397 * peso) + (4.799 * altura) - (5.677 * edad));
			
		} 
		
		
		return tmb;
		
	}

	@Override
	public boolean condiciones(float peso, float altura, int edad) throws DatosException {
		boolean puedecalcular = true;
		
		if (peso < 40 && peso > 80) {
			puedecalcular = false;
			throw new DatosException("peso");
			
		} else if (altura < 140 && altura > 180) {
			puedecalcular = false;
			throw new DatosException("altura");
			
		} else if (edad <= 15) {
			puedecalcular = false;
			throw new DatosException("edad");
			
		}
		return puedecalcular;
	}
	
	

}
