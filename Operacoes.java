import java.io.*;
import java.util.ArrayList;
import java.util.List;

//classe responsavel por todas as operacoes 
public class Operacoes {
    //lista principal das pessoas
    static List<Pessoa> listaPessoa = new ArrayList<>();

    //le todos os dados do arquivo csv e preenche na lista
    protected static void lerArquivo(){
        try(BufferedReader ler = new BufferedReader(new FileReader("pessoal.csv"))){
            String linha;
            ler.readLine(); //pula o cabeçalho
            while((linha = ler.readLine()) != null){
                //separa os dados por ";" e preenche as variaveis
                String[] dados = linha.split(";", -1);              
                String matricula = dados[0];
                String nome = dados[1];
                String email = dados[2];
                String senha = dados[3];
                String cargo = dados[4];
                String turma = dados[5];
                String setor = dados[6];

                //cria objeto conforme o tipo de cargo e adiciona na lista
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

    //coloca todos em ordem pelo tipo de cargo (Geral, Discente, Docente)
    private static void organizarLista(){
        List<Pessoa> discente = new ArrayList<>();
        List<Pessoa> geral = new ArrayList<>();
        List<Pessoa> docente = new ArrayList<>();

        for (int i=0; i<listaPessoa.size(); i++) {
            Pessoa p = listaPessoa.get(i);
            switch (p.getCargo()) {
                case "Discente":
                    discente.add(p);
                    break;

                case "Geral":
                    geral.add(p);
                    break;

                case "Docente":
                    docente.add(p);
                    break;
                }
        }

        listaPessoa.clear();
        listaPessoa.addAll(geral);
        listaPessoa.addAll(discente);
        listaPessoa.addAll(docente);
    }

    //Insere a pessoa na lista
    public static void inserir(String[] novosDados){
        String matricula = novosDados[0];
        String nome = novosDados[1];
        String email = novosDados[2];
        String senha = novosDados[3];
        String cargo = novosDados[4];
        String turma = novosDados[5];
        String setor = novosDados[6];
        //adiciona na lista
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
        organizarLista();

        //escreve e salva no arquivo
        try (BufferedWriter atualiza = new BufferedWriter(new FileWriter("pessoal.csv"))) {
            atualiza.write("matrícula;nome;email;senha;cargo;turma;setor");
            atualiza.newLine();
            for (int i=0; i<listaPessoa.size(); i++) {
                Pessoa p = listaPessoa.get(i);
                String linha = p.matricula + ";" + p.nome + ";" + p.email + ";" + p.senha + ";" + p.cargo + ";" + p.getTurma() + ";" + p.getSetor();

                atualiza.write(linha);
                atualiza.newLine();
            }

        } catch (IOException e) {
            System.out.println("Erro ao escrever no arquivo");
        }
    }
    
    //Remove a pessoa da lista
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
    public static void atualizar(Pessoa pessoaAtualizada, String[] novosDados) {

        if (!novosDados[0].isEmpty()){
            pessoaAtualizada.matricula = novosDados[0];
        }
        if (!novosDados[1].isEmpty()){
            pessoaAtualizada.nome = novosDados[1];
        }
        if (!novosDados[2].isEmpty()){
            pessoaAtualizada.email = novosDados[2];
        }
        if (!novosDados[3].isEmpty()){
            pessoaAtualizada.senha = novosDados[3];
        }
        if(pessoaAtualizada.getCargo().equals("Discente") && !novosDados[5].isEmpty()){
            ((Discente)pessoaAtualizada).setTurma(novosDados[5]);
        }
        if(pessoaAtualizada.getCargo().equals("Geral") && !novosDados[6].isEmpty()){
            ((Geral)pessoaAtualizada).setSetor(novosDados[6]);
        }
        organizarLista();

        try (BufferedWriter atualiza = new BufferedWriter(new FileWriter("pessoal.csv"))) {
            atualiza.write("matrícula;nome;email;senha;cargo;turma;setor");
            atualiza.newLine();
            for (int i=0; i<listaPessoa.size(); i++) {
                Pessoa p = listaPessoa.get(i);
                String linha = p.matricula + ";" + p.nome + ";" + p.email + ";" + p.senha + ";" + p.cargo + ";" + p.getTurma() + ";" + p.getSetor();

                atualiza.write(linha);
                atualiza.newLine();
            }

        } catch (IOException e) {
            System.out.println("Erro ao escrever no arquivo");
        }
    }

    //busca pessoa pela matricula 
    public static Pessoa buscarPorMatricula (String matricula){
        for (int i = 0; i < listaPessoa.size(); i++) {
            Pessoa p = listaPessoa.get(i);

            if(p.getMatricula().equals(matricula)){
                return p;
            }
        }
        
        return null;
    }    
}
