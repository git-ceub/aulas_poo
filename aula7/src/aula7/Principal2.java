package aula7;

import javax.swing.JOptionPane;

public class Principal2 {
	
	public static void main(String[] args) {
		
		String nome = JOptionPane.
				showInputDialog("Informe o nome");
		String ra = "12345678";
		int idade = Integer.valueOf(JOptionPane.
				showInputDialog("Informe idade"));
		
		System.out.println(idade);
		
		Endereco end = new Endereco();
		end.setCep("71909000");
		end.setLogradouro("Quadra 103 lote 03");
		end.setNumero(13);
		
		// Exemplo de composição
		Aluno a1 = new Aluno(nome, ra, end);
		a1.setCpf("999999999");
		
		System.out.println(a1.getNome() + 
				           " - " + 
				           a1.getRa() +
				           " - " +
				           a1.getCpf() +
				           " - " +
				           a1.getEndereco().getLogradouro());
		
	}

}
