import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Crud extends JFrame {
    private Container container = getContentPane();
    private GridBagLayout layout = new GridBagLayout();
    private GridBagConstraints restricoes = new GridBagConstraints();

    private JTextField novaMatricula, novoNome, novoEmail, novoCargo, novaTurma, novoSetor;
    private JButton botaoSalvar, botaoDeletar, botaoAtualizar, botaoProcurar;

    //imprime a tabela
    private JScrollPane tabela(){
        String[] coluna = {"Matricula", "Nome", "Email", "Cargo", "Senha", "Turma", "Setor"};

        DefaultTableModel modelo = new DefaultTableModel(coluna, 0){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };

        for(int i=0; i<Pessoa.listaPessoa.size(); i++){
            Pessoa d = Pessoa.listaPessoa.get(i);
            String[] linha = {d.getMatricula(), d.getNome(), d.getEmail(), d.getCargo(), d.getSenha(), d.getTurma(), d.getSetor()};
            modelo.addRow(linha);
        }

        JTable tabela = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabela);
        return scroll;
    }

    //imprime o formulario de cadastro
    private JPanel cadastrarUsuario(){
        JPanel painel = new JPanel(new GridLayout(7, 2, 10, 10));

        painel.add(new JLabel("Matricula"));
        novaMatricula = new JTextField();
        painel.add(novaMatricula);

        painel.add(new JLabel("Nome"));
        novoNome = new JTextField();
        painel.add(novoNome);

        painel.add(new JLabel("Email"));
        novoEmail = new JTextField();
        painel.add(novoEmail);

        painel.add(new JLabel("Cargo"));
        novoCargo = new JTextField();
        painel.add(novoCargo);

        painel.add(new JLabel("Turma"));
        novaTurma = new JTextField();
        painel.add(novaTurma);

        painel.add(new JLabel("Setor"));
        novoSetor = new JTextField();
        painel.add(novoSetor);

        botaoSalvar = new JButton("Salvar");
        painel.add(new JLabel()); 
        painel.add(botaoSalvar);

        botaoSalvar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e){
            String matricula = novaMatricula.getText();
            String nome = novoNome.getText();
            String email = novoEmail.getText();
            String cargo = novoCargo.getText();
            String turma = novaTurma.getText();
            String setor = novoSetor.getText();

            //para nao deixar enviar vazio
            if (matricula.isEmpty() || nome.isEmpty() || email.isEmpty() || cargo.isEmpty() || turma.isEmpty() || setor.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Preencha todos os campos!");
                return;
            }

            JOptionPane.showMessageDialog(null, "Salvo!");
            }
        });

        return painel;
    }

    //so para ilutrar, falta implementar
    private JPanel botoesUsuario(){
        JPanel painel = new JPanel(new GridLayout(7, 2, 10, 10));
        botaoDeletar = new JButton("Deletar");
        painel.add(botaoDeletar);

        botaoAtualizar = new JButton("Atualizar");
        painel.add(botaoAtualizar);
        return painel;
    }

/*
    private JPanel procurarUsuario(){
        JPanel painel = new JPanel(new GridLayout(7, 2, 10, 10));
        painel.add(new JLabel("Procurar matricula: "));
        novaMatricula = new JTextField();
        painel.add(novaMatricula);

        botaoProcurar = new JButton("Procurar");
        painel.add(new JLabel()); 
        painel.add(botaoProcurar);

        return painel;
    }
*/
    private void adicionarComponente(Component componente, int linha, int coluna, int largura, int altura){
        //configura as restricoes do GridBagConstraints
        restricoes.gridx = coluna;
        restricoes.gridy = linha;

        restricoes.gridwidth = largura;
        restricoes.gridheight = altura;

        restricoes.weightx =1;
        restricoes.weighty = 1;

        restricoes.fill = GridBagConstraints.BOTH;

        layout.setConstraints(componente, restricoes);
        container.add(componente);
    }

    public Crud(){
        super("JAVA CRUD");
        container.setLayout(layout);
        adicionarComponente(tabela(), 0, 0, 3, 1);
        adicionarComponente(cadastrarUsuario(), 1, 0, 1, 1);
        adicionarComponente(botoesUsuario(), 1, 1, 1, 1);
        //adicionarComponente(procurarUsuario(), 2, 0, 3, 1);

        setSize(900, 700);
        setLocation(600, 200);
        setVisible(true);
        setResizable(false);
    }


    public static void main( String args[] ){
        Pessoa.lerArquivo();
        Crud aplicacao = new Crud();
        aplicacao.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
    }
}