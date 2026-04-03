import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Docente extends Pessoa{
    static List<Docente> listaDocente = new ArrayList<>();

     public Docente(String matricula, String nome, String email, String senha, String cargo, String turma, String setor) {
        super(matricula, nome, email, senha, cargo, turma, setor);
    }

    public static void docenteArquivo() throws IOException{
        BufferedReader ler = new BufferedReader(new FileReader("pessoal.csv"));
        String linha;
        
        while((linha = ler.readLine()) != null){
            String[] dados = linha.split(";", -1);
            if(dados[4].equals("Docente")){                
                listaDocente.add( new Docente(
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