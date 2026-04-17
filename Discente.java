public class Discente extends Pessoa{
    private String turma;

    public Discente(String matricula, String nome, String email, String senha, String cargo, String turma) {
        super(matricula, nome, email, senha, cargo);
        this.turma = turma;
    }

    @Override
    public String getTurma(){
        return turma;
    }

    @Override
    public void atualizaSetorTurma(String[] dados){
        this.turma = dados[5];
    }

}
