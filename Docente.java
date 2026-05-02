public class Docente extends Pessoa{
    //construtor da classe Docente
    public Docente(String matricula, String nome, String email, String senha, String cargo) {
        super(matricula, nome, email, senha, cargo);
    }
}
//NAO possui atributos extras alem dos herdados da classe Pessoa