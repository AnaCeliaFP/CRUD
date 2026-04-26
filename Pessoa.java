import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Pessoa {
    static List<Pessoa> listaPessoa = new ArrayList<>();
	protected String matricula, nome, email, senha, cargo;

	public Pessoa(String matricula, String nome, String email, String senha, String cargo) {
		this.matricula = matricula;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
		this.cargo = cargo;
	}

    //adiciona todas as pessoas do arquvio na listaPessoa
    protected static void lerArquivo(){
        try(BufferedReader ler = new BufferedReader(new FileReader("pessoal.csv"))){
            String linha;
            ler.readLine();
            while((linha = ler.readLine()) != null){
                String[] dados = linha.split(";", -1);              
                String matricula = dados[0];
                String nome = dados[1];
                String email = dados[2];
                String senha = dados[3];
                String cargo = dados[4];
                String turma = dados[5];
                String setor = dados[6];

                switch (cargo) {
                    case "Discente":
                        listaPessoa.add(new Discente(matricula, nome, email, senha, cargo, turma));
                        break;

                    case "Geral":
                        listaPessoa.add(new Geral(matricula, nome, email, senha, cargo, setor));
                        break;

                    case "Docente":
                        listaPessoa.add(new Docente(matricula, nome, email, senha, cargo));
                        break;
                }
            }
            ler.close();
        } catch(IOException e){
            System.out.println("Erro ao ler o arquivo");
        }
    }

    //Inserir a pessoa na lista
    public static void inserir(Pessoa novaPessoa){
        //adiciona na lista
        listaPessoa.add(novaPessoa);

        //escreve no arquivo
        try(BufferedWriter escreve = new BufferedWriter(new FileWriter("pessoal.csv"))){
            escreve.write("matricula;nome;email;senha;cargo;turma;setor");
            escreve.newLine();

            for(int i=0; i< listaPessoa.size(); i++){
                Pessoa p = listaPessoa.get(i);

                String linha = p.matricula + ";" + p.nome + ";" + p.email + ";" +
                   p.senha + ";" + p.cargo + ";" +
                   p.getTurma() + ";" + p.getSetor();

                escreve.write(linha);
                escreve.newLine();
            }
        } catch(IOException e){
            System.out.println("Erro ao inserir no arquivo");
        }
    }
    
    //Deletar
    public static void deletar(Pessoa pessoaRemover) {
        listaPessoa.remove(pessoaRemover);

        try (BufferedWriter remover = new BufferedWriter(new FileWriter("pessoal.csv"))) {
            remover.write("matrícula;nome;email;senha;cargo;turma;setor");
            remover.newLine();

            for (int i=0; i<listaPessoa.size(); i++) {
                Pessoa p = listaPessoa.get(i);
                String linha = p.matricula + ";" + p.nome + ";" + p.email + ";" +
                            p.senha + ";" + p.cargo + ";" +
                            p.getTurma() + ";" + p.getSetor();

                remover.write(linha);
                remover.newLine();
            }

        } catch (IOException e) {
            System.out.println("Erro ao escrever no arquivo");
        }
    }

    //atualiza e escreve no arquivo
    public void atualizar(Pessoa pessoaAtualizada, String[] novosDados) {

        if (!novosDados[0].isEmpty())
            pessoaAtualizada.matricula = novosDados[0];

        if (!novosDados[1].isEmpty())
            pessoaAtualizada.nome = novosDados[1];

        if (!novosDados[2].isEmpty())
            pessoaAtualizada.email = novosDados[2];

        if (!novosDados[3].isEmpty())
            pessoaAtualizada.senha = novosDados[3];

        if (!novosDados[4].isEmpty())
            pessoaAtualizada.cargo = novosDados[4];

        pessoaAtualizada.atualizaSetorTurma(novosDados);

        try (BufferedWriter atualiza = new BufferedWriter(new FileWriter("pessoal.csv"))) {
            atualiza.write("matrícula;nome;email;senha;cargo;turma;setor");
            atualiza.newLine();
            for (int i=0; i<listaPessoa.size(); i++) {
                Pessoa p = listaPessoa.get(i);
                String novaLinha = p.matricula + ";" + p.nome + ";" + p.email + ";" + p.senha + ";" + p.cargo + ";" + p.getTurma() + ";" + p.getSetor();

                atualiza.write(novaLinha);
                atualiza.newLine();
            }

        } catch (IOException e) {
            System.out.println("Erro ao escrever no arquivo");
        }
    }

    public static Pessoa buscarPorMatricula (String matricula){
        for (int i = 0; i < listaPessoa.size(); i++) {
            Pessoa p = listaPessoa.get(i);

            if(p.getMatricula().equals(matricula)){
                return p;
            }
        }
        
        return null;
    }

    public void atualizaSetorTurma(String[] dados){}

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
        return "";
    }

    public String getSetor(){
        return "";
    }

    //para garantir segurança
    public String getSenha(){
        String senhaAlterada;
        senhaAlterada = senha.replaceAll(".", "*");
        return senhaAlterada;
    }
}