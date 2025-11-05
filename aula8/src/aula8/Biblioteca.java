package aula8;

import java.util.ArrayList;

public class Biblioteca {
	
	private String nome;
	private ArrayList<Livro> livros = new ArrayList<Livro>();
	
	public Biblioteca(ArrayList<Livro> livros) {
		this.livros = livros;
	}
	
	public void adicionarLivro(Livro livro) {
		this.livros.add(livro);
	}
	public void removerLivro(Livro livro) {
		this.livros.remove(livro);
	}
	
	public void listarLivros() {
		for (Livro livro : livros) {
			System.out.println(livro.getTitulo());
		}
	}
	
	public void listarLivros(boolean transformarParaMaiusculo) {
		for (Livro livro : livros) {
			if(transformarParaMaiusculo) {
				System.out.println(livro.getTitulo().toUpperCase());
			} else {
				System.out.println(livro.getTitulo().toLowerCase());
			}
			
		}
	}
	
	
	public ArrayList<Livro> getLivros() {
		return livros;
	}
	public void setLivros(ArrayList<Livro> livros) {
		this.livros = livros;
	}
	public String getNome() {
		return nome.toUpperCase();
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
}
