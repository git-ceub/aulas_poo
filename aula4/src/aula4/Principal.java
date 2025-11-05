package aula4;

public class Principal {
	
	public static void main(String[] args) {
		
		Tese t1 = new Tese();
		t1.setAno(1989);
		t1.setAutor("Molina");
		System.out.println(t1.getAutor());
		
		Livro l1 = new Livro();
		l1.setAutor("José Silva");
		System.out.println(l1.getAutor());
		
	}

}
