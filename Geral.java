public class Geral extends Pessoa{
    private String setor;

    public Geral(String matricula, String nome, String email, String senha, String cargo, String setor) {
        super(matricula, nome, email, senha, cargo);
        this.setor = setor;
    }

    @Override
    public String getSetor(){
        return setor;
    }

    @Override
    public void atualizaSetorTurma(String[] dados){
        this.setor = dados[6];
    }
}