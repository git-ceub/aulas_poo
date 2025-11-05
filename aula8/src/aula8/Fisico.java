package aula8;

public class Fisico extends Livro {
	
	private int gramatura;

	public int getGramatura() {
		return gramatura;
	}

	public void setGramatura(int gramatura) {
		this.gramatura = gramatura;
	}
	
	public void ler() {
		System.err.println("Lendo livro fisico");
	}
	

}
