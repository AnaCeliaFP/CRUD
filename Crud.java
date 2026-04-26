import java.awt.*;
import java.awt.event.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class Crud extends JFrame {
    private JTable tabela;
    private DefaultTableModel modelo;
    private Container container = getContentPane();
    private GridBagLayout layout = new GridBagLayout();
    private GridBagConstraints restricoes = new GridBagConstraints();

    private JTextField novaMatricula, novoNome, novoEmail, novaSenha, novoCargo, novaTurma, novoSetor;
    private JButton botaoSalvar, botaoDeletar, botaoAtualizar, botaoProcurar;

    //imprime a tabela
    private JScrollPane tabela() {
        String[] coluna = {"Matricula", "Nome", "Email", "Cargo", "Senha", "Turma", "Setor"};

        modelo = new DefaultTableModel(coluna, 0){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };

        for (Pessoa p : Pessoa.listaPessoa) {
            String[] linha = {
                p.getMatricula(), p.getNome(), p.getEmail(),
                p.getCargo(), p.getSenha(), p.getTurma(), p.getSetor()
            };
            modelo.addRow(linha);
        }

        tabela = new JTable(modelo);
        return new JScrollPane(tabela);
    }

    private void atualizarTabela() {
        modelo.setRowCount(0);

        for (Pessoa p : Pessoa.listaPessoa) {
            String[] linha = {
                p.getMatricula(), p.getNome(), p.getEmail(),
                p.getCargo(), p.getSenha(), p.getTurma(), p.getSetor()
            };
            modelo.addRow(linha);
        }
    }


    //imprime o formulario de cadastro
    private JPanel cadastrarUsuario(){
        JPanel painel = new JPanel(new GridLayout(8, 2, 10, 10));

        painel.add(new JLabel("Matricula"));
        novaMatricula = new JTextField();
        painel.add(novaMatricula);

        painel.add(new JLabel("Nome"));
        novoNome = new JTextField();
        painel.add(novoNome);

        painel.add(new JLabel("Email"));
        novoEmail = new JTextField();
        painel.add(novoEmail);
    
        painel.add(new JLabel("Senha"));
        novaSenha = new JTextField();
        painel.add(novaSenha);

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
            String senha = novaSenha.getText();
            String cargo = novoCargo.getText();
            String turma = novaTurma.getText();
            String setor = novoSetor.getText();

            //Para não deixar mandar sem preencher
            if (matricula.isEmpty() || nome.isEmpty() || email.isEmpty() || senha.isEmpty() || cargo.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Preencha os campos obrigatórios!");
                return;
            }

            //Validação específica por cargo
            switch (cargo.trim().toLowerCase()) {

                case "discente":
                    if (turma.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Discente precisa de turma!");
                        return;
                    }
                    break;

                case "geral":
                    if (setor.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Geral precisa de setor!");
                        return;
                    }
                    break;

                case "docente":
                    // não precisa validar turma nem setor
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Cargo inválido!");
                    return;
            }

            JOptionPane.showMessageDialog(null, "Salvo!");
            }
        });

        return painel;
    }

    //Botoes
    private JPanel botoesUsuario() {
        JPanel painel = new JPanel(new GridLayout(7, 2, 10, 10));

        botaoDeletar = new JButton("Deletar");

        botaoDeletar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int linha = tabela.getSelectedRow(); //Qual linha o usuário clicou

                //Nada selecionado
                if (linha == -1) {
                    JOptionPane.showMessageDialog(null, "Selecione uma pessoa!");
                    return;
                }

                //Pega os dados da pessoa selecionada
                Pessoa p = Pessoa.listaPessoa.get(linha);
                String nome = p.getNome();

                //Confirmação
                int opcao = JOptionPane.showConfirmDialog(
                    null,
                    "Tem certeza que deseja deletar " + nome + "?",
                    "Confirmação",
                    JOptionPane.YES_NO_OPTION
                );

                if (opcao == JOptionPane.YES_OPTION) {
                    Pessoa.deletar(p);
                    atualizarTabela();
                    JOptionPane.showMessageDialog(null, "Deletado!");
                }
            }
        });

        painel.add(botaoDeletar);

        botaoAtualizar = new JButton("Atualizar");
        painel.add(botaoAtualizar);

        botaoAtualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int linha = tabela.getSelectedRow(); //Qual linha o usuário clicou

                //Nada selecionado
                if (linha == -1) {
                    JOptionPane.showMessageDialog(null, "Selecione uma pessoa!");
                    return;
                }

                //Pega a pessoa atual (antes de editar)
                Pessoa p = Pessoa.listaPessoa.get(linha);

                //Lê os novos dados dos campos
                String[] novosDados = {
                    novaMatricula.getText(),
                    novoNome.getText(),
                    novoEmail.getText(),
                    novaSenha.getText(),
                    novoCargo.getText(),
                    novaTurma.getText(),
                    novoSetor.getText()
                };

                //Confirmação
                int opcao = JOptionPane.showConfirmDialog(
                    null,
                    "Tem certeza que deseja atualizar " + p.getNome() + "?",
                    "Confirmação",
                    JOptionPane.YES_NO_OPTION
                );

                if (opcao == JOptionPane.YES_OPTION) {
                    p.atualizar(p, novosDados);
                    atualizarTabela(); 
                    JOptionPane.showMessageDialog(null, "Atualizado!");
                }
            }
        });

        return painel;
    }

    private JPanel procurarUsuario(){
        JPanel painel = new JPanel(new GridLayout(7, 2, 10, 10));

        painel.add(new JLabel("Procurar matricula: "));
        JTextField campoDeBusca = new JTextField();
        painel.add(campoDeBusca);

        botaoProcurar = new JButton("Procurar");
        painel.add(new JLabel()); 
        painel.add(botaoProcurar);

        botaoProcurar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String matricula = campoDeBusca.getText();

                Pessoa p = Pessoa.buscarPorMatricula(matricula);

                if (p == null) {
                    JOptionPane.showMessageDialog(null, "Pessoa não encontrada!");
                    return;                    
                }

                //Selecionar na tabela
                for (int i=0; i < tabela.getRowCount(); i++) {
                    if (tabela.getValueAt(i, 0).equals(matricula)) {
                        tabela.setRowSelectionInterval(i, i);
                        break;
                    }
                }

                JOptionPane.showMessageDialog(null, "Encontrado: " + p.getNome());
            }
        });

        return painel;
    }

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
        adicionarComponente(procurarUsuario(), 2, 0, 3, 1);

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

