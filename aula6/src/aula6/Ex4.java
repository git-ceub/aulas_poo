package aula6;

import java.util.ArrayList;

public class Ex4 {
	
	// Crie uma função que receba um ArrayList de números 
	// inteiros e retorne o índice do menor número na lista.
	public static void main(String[] args) {
		
		ArrayList<Integer> numeros = new ArrayList<Integer>();
		
		numeros.add(10);
		numeros.add(15);
		numeros.add(18);
		numeros.add(7);
		numeros.add(20);
		

		System.out.println(retornarMenorIndice(numeros));
	}
	
	public static Integer retornarMenorIndice(ArrayList<Integer> numeros) {
		Integer menor = Integer.MAX_VALUE;
		Integer indiceMenor = 0;
		for (int i = 0; i < numeros.size(); i++) {
			if(numeros.get(i) < menor) {
				menor = numeros.get(i);
				indiceMenor = i;
			}
		}
		return indiceMenor;
	}

}
