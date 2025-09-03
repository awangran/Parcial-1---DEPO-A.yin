package logica;

public abstract class Genero {
	
	private float peso;
	
	private float altura;
	
	private int edad;
	
	public Genero(float peso, float altura, int edad) {
		this.setPeso(peso);
		this.setAltura(altura);
		this.setEdad(edad);
	}
	
	public float getPeso() {
		return peso;
	}

	public void setPeso(float peso) {
		this.peso = peso;
	}

	public float getAltura() {
		return altura;
	}

	public void setAltura(float altura) {
		this.altura = altura;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}
	
	public abstract float calcularTMB(float peso, float altura, int edad);
	
	public abstract boolean condiciones(float peso, float altura, int edad);

	
}
