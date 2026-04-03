import java.io.IOException;

public class Pessoa {
	protected String matricula, nome, email, senha, cargo, turma, setor;
	public Pessoa(String matricula, String nome, String email, String senha, String cargo, String turma, String setor) {
		this.matricula = matricula;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
		this.cargo = cargo;
		this.turma = turma;
		this.setor = setor;
	}

    public static void main(String[] args) throws IOException{
		
    }    
}
