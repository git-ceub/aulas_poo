package aula7;

public class Principal {
	
	public static void main(String[] args) {
		
		Aluno a1 = new Aluno();
		a1.setNome("José da Silva");
		a1.setRa("12345678");
		a1.setCpf("987.987.987-98");
		
		// Exemplo de agregação
		Endereco end = new Endereco();
		end.setCep("71909000");
		end.setLogradouro("Quadra 103 lote 03");
		end.setNumero(13);
		
		a1.setEndereco(end);
		
		System.out.println(a1.getNome() + 
				           " - " + 
				           a1.getRa() +
				           " - " +
				           a1.getEndereco().getLogradouro());
		
	}

}
