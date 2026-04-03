import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Discente extends Pessoa{
    static List<Discente> listaDiscente = new ArrayList<>();

     public Discente(String matricula, String nome, String email, String senha, String cargo, String turma, String setor) {
        super(matricula, nome, email, senha, cargo, turma, setor);
    }

    public static void discenteArquivo() throws IOException{
        BufferedReader ler = new BufferedReader(new FileReader("pessoal.csv"));
        String linha;
        
        while((linha = ler.readLine()) != null){
            String[] dados = linha.split(";", -1);
            if(dados[4].equals("Discente")){                
                listaDiscente.add( new Discente(
                    dados[0],
                    dados[1],
                    dados[2],
                    dados[3],
                    dados[4],
                    dados[5],
                    dados[6]
                ));
            }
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
}