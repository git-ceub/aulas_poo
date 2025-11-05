package aula4;

public class Material {
	
	private String titulo;
	private int ano;
	private String autor;
	
	public void emprestado(String tipo) {
		System.out.println(tipo + " emprestado(a)");
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public String getAutor() {
		return autor.toUpperCase();
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}
	
}
