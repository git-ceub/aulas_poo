package aula2;

public class Principal {
	
	public static void main(String[] args) {
		
		Carro c1 = new Carro();
		c1.modelo = "Pulse";
		c1.marca = "Fiat";
		c1.ano = 2024;
		System.out.println(c1.modelo + 
				           " - " + 
				           c1.marca +
				           " - " + c1.ano);
		
	}
}
