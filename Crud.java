import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.TitledBorder;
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
        atualizarTabela();

        tabela = new JTable(modelo);
        return new JScrollPane(tabela);
    }

    private void atualizarTabela() {
        modelo.setRowCount(0);

        for(int i=0; i<Pessoa.listaPessoa.size(); i++){
            Pessoa p = Pessoa.listaPessoa.get(i);            
            String[] linha = {
                p.getMatricula(), p.getNome(), p.getEmail(), p.getCargo(), p.getSenha(), p.getTurma(), p.getSetor()
            };
            modelo.addRow(linha);
        }
    }

    //imprime o formulario
    private JPanel formulario(){
        JPanel painel = new JPanel(new GridLayout(7, 2, 10, 10));
        TitledBorder titulo = BorderFactory.createTitledBorder("Formulário");
        titulo.setTitleJustification(TitledBorder.CENTER);
        painel.setBorder(titulo);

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

        return painel;
    }

    private JPanel inserir(){
        JPanel painel = new JPanel();
        botaoSalvar = new JButton("Inserir");
        botaoSalvar.setPreferredSize(new Dimension(100, 50));
        painel.add(botaoSalvar);

        botaoSalvar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
            String matricula = novaMatricula.getText();
            String nome = novoNome.getText();
            String email = novoEmail.getText();
            String senha = novaSenha.getText();
            String cargo = novoCargo.getText();
            String turma = novaTurma.getText();
            String setor = novoSetor.getText();
            String cargoFormatado = cargo.trim().toLowerCase();

            //Para não deixar mandar sem preencher
            if (matricula.isEmpty() || nome.isEmpty() || email.isEmpty() || senha.isEmpty() || cargo.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Preencha os campos obrigatórios!");
                return;
            }

            //Validação específica por cargo
            switch (cargoFormatado) {
                case "discente":
                    if (turma.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Discente precisa de turma!");
                        return;
                    }
                    cargo = "Discente";
                    break;

                case "geral":
                    if (setor.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Geral precisa de setor!");
                        return;
                    }
                    cargo = "Geral";
                    break;

                case "docente":
                    // não precisa validar turma nem setor
                    cargo = "Docente";
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Cargo inválido!");
                    return;
            }
            String[] novosDados = {matricula, nome, email, senha, cargo, turma, setor};
            Pessoa.inserir(novosDados);
            atualizarTabela();
            JOptionPane.showMessageDialog(null, "Salvo!");
            }
        });
        return painel;
    }

    private JPanel deletar(){
        JPanel painel = new JPanel();
        botaoDeletar = new JButton("Deletar");
        botaoDeletar.setPreferredSize(new Dimension(100, 50));
        painel.add(botaoDeletar);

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

        return painel;
    }
    
    private JPanel atualizar() {
        JPanel painel = new JPanel();
        botaoAtualizar = new JButton("Atualizar");
        botaoAtualizar.setPreferredSize(new Dimension(100, 50));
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
                String cargo = p.getCargo();
                String cargoFormatado = cargo.trim().toLowerCase();
                String novoCargoFormatado = novoCargo.getText().trim().toLowerCase();

                if(!novoCargoFormatado.isEmpty() && !novoCargoFormatado.equals(cargoFormatado)){
                    JOptionPane.showMessageDialog(null, "O cargo não pode ser alterado!");
                    return;
                } 

                //Lê os novos dados dos campos
                String[] novosDados = {
                    novaMatricula.getText(),
                    novoNome.getText(),
                    novoEmail.getText(),
                    novaSenha.getText(),
                    cargo,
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
        JPanel painel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        painel.setBorder(BorderFactory.createTitledBorder("Procurar"));

        painel.add(new JLabel("Matricula completa: "));
        JTextField campoDeBusca = new JTextField(10);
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

    private JPanel orientacoes(){
        JPanel painel = new JPanel(new GridLayout(3, 1, 10, 10));
        TitledBorder titulo = BorderFactory.createTitledBorder("Orientações para uso");
        titulo.setTitleJustification(TitledBorder.CENTER);
        painel.setBorder(titulo);

        painel.add(new JLabel("Para atualizar, selecione uma pessoa na tabela e escreva no formulário.  ATENÇÃO: Não é possivel atualizar o cargo."));
        painel.add(new JLabel("Para deletar, selecione uma pessoa na tabela."));
        painel.add(new JLabel("Para procurar por um usuário, a matricula preenchida deve estar completa."));

        return painel;
    }

    public Crud(){
        super("JAVA CRUD");
        container.setLayout(layout);
        adicionarComponente(tabela(), 0, 4, 3, 1);
        adicionarComponente(formulario(), 0, 0, 3, 1);
        adicionarComponente(inserir(), 1, 0, 1, 1);
        adicionarComponente(atualizar(), 1, 1, 1, 1);
        adicionarComponente(deletar(), 1, 2, 1, 1);
        adicionarComponente(new JLabel(), 1, 3, 1, 1);
        adicionarComponente(procurarUsuario(), 1, 4,1, 1);
        adicionarComponente(orientacoes(), 2, 0,5, 1);

        setSize(1200, 800);
        setLocation(0, 0);
        setVisible(true);
        setResizable(false);
    }


    public static void main( String args[] ){
        Pessoa.lerArquivo();
        Crud aplicacao = new Crud();
        aplicacao.setDefaultCloseOperation( JFrame.EXIT_ON_CLOSE );
    }
}