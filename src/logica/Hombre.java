package logica;

public class Hombre extends Genero{

	public Hombre(float peso, float altura, int edad) {
		super(peso, altura, edad);
	
	}

	@Override
	public float calcularTMB(Genero hombre) throws DatosException {
		float tmb = 0;
		
		float peso = hombre.getPeso();
		
		float altura = hombre.getAltura();
		
		int edad = hombre.getEdad();
		
		if (condiciones(peso, altura, edad)) {
			tmb =  (float) (447.593 + (9.247 * peso) + (3.098 * altura) - (4.33 * edad));
			
		}
		
		return tmb;
	}

	@Override

	public boolean condiciones(float peso, float altura, int edad) throws DatosException {
		boolean puedecalcular = true;
		
		if (peso < 60 && peso > 110) {
			puedecalcular = false;
			throw new DatosException("peso");
			
		} else if (altura < 160 && altura > 195) {
			puedecalcular = false;
			throw new DatosException("altura");
			
		} else if (edad < 15) {
			puedecalcular = false;
			throw new DatosException("edad");
		}
		
		return puedecalcular;
	}

}
