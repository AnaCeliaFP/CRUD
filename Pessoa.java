
public abstract class Pessoa {

    //atributos comuns entre as pessoas
	protected String matricula, nome, email, senha, cargo;

    //construtor da classe Pessoa
	public Pessoa(String matricula, String nome, String email, String senha, String cargo) {
		this.matricula = matricula;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
		this.cargo = cargo;
	}

    //métodos para acessar os atributos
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

    //métodos para acessar os atributos específicos de cada cargo, retornando vazio para os cargos que não possuem o atributo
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