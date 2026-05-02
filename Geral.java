public class Geral extends Pessoa{
    //atributo especifico de geral
    private String setor;

    //construtor da classe Geral
    public Geral(String matricula, String nome, String email, String senha, String cargo, String setor) {
        super(matricula, nome, email, senha, cargo);
        this.setor = setor;
    }

    //sobrescreve metodo da classe Pessoa
    @Override
    public String getSetor(){
        return setor;
    }

    //permite alterar o setor do geral
    public void setSetor(String setor){
        this.setor = setor;
    }
}