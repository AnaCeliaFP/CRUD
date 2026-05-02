public class Discente extends Pessoa{
    //atributo especifico de aluno
    private String turma;

    //construtor da classe Discente
    public Discente(String matricula, String nome, String email, String senha, String cargo, String turma) {
        super(matricula, nome, email, senha, cargo);
        this.turma = turma;
    }

    //sobrescreve o método getTurma para retornar a turma do discente
    @Override
    public String getTurma(){
        return turma;
    }

    //permite alterar a turma do discente
    public void setTurma(String turma){
        this.turma = turma;
    }
}
