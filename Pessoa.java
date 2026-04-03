import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Pessoa {
	static List<Pessoa> listaPessoa = new ArrayList<>();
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

	public static void lerArquivo() throws IOException{
        BufferedReader ler = new BufferedReader(new FileReader("pessoal.csv"));
        String linha;
        
        while((linha = ler.readLine()) != null){
            String[] dados = linha.split(";", -1);              
                listaPessoa.add( new Pessoa(
                    dados[0],
                    dados[1],
                    dados[2],
                    dados[3],
                    dados[4],
                    dados[5],
                    dados[6]
                ));
        }
		ler.close();
	}

	public String getMatricula(){
        return matricula;
    }
    
    public String getNome(){
        return nome;
    }

    public String getEmail(){
        return email;
    }

    public String getCargo(){
        return cargo;
    }

	public String getTurma(){
        return turma;
    }

	public String getSetor(){
        return setor;
    } 
}
