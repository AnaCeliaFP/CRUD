import javax.swing.*;
import java.awt.event.*;

public class Crud extends JFrame{

    //para receber dados do usuario, o qual ele consegue digitar
    JTextField txtMatricula, txtNome, txtEmail, txtCargo, txtTurma, txtSetor;
    JButton botaoSalvar;

    //construtor
    public Crud() {

        setTitle("Cadastro");
        //tamanho da janela
        setSize(500, 300);
        //fecha o programa quando fecha a janela
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblMatricula = new JLabel("Matricula");
        //pra definir a posição
        lblMatricula.setBounds(10, 10, 100, 20);
        add(lblMatricula);

        //cria o campo pra digitar
        txtMatricula = new JTextField();
        txtMatricula.setBounds(100, 10, 150, 20);
        add(txtMatricula);

        JLabel lblNome = new JLabel("Nome");
        lblNome.setBounds(10, 40, 100, 20);
        add(lblNome);

        txtNome = new JTextField();
        txtNome.setBounds(100, 40, 150, 20);
        add(txtNome);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(10, 70, 100, 20);
        add(lblEmail);

        txtEmail = new JTextField();
        txtEmail.setBounds(100, 70, 150, 20);
        add(txtEmail);

        JLabel lblCargo = new JLabel("Cargo");
        lblCargo.setBounds(10, 100, 100, 20);
        add(lblCargo);

        txtCargo = new JTextField();
        txtCargo.setBounds(100, 100, 150, 20);
        add(txtCargo);

        JLabel lblTurma = new JLabel("Turma");
        lblTurma.setBounds(10, 130, 100, 20);
        add(lblTurma);

        txtTurma = new JTextField();
        txtTurma.setBounds(100, 130, 150, 20);
        add(txtTurma);

        JLabel lblSetor = new JLabel("Setor");
        lblSetor.setBounds(10, 160, 100, 20);
        add(lblSetor);

        txtSetor = new JTextField();
        txtSetor.setBounds(100, 160, 150, 20);
        add(txtSetor);

        botaoSalvar = new JButton("Salvar");
        botaoSalvar.setBounds(100, 180, 100, 30);
        add(botaoSalvar);

        //quando clica no botao
        botaoSalvar.addActionListener(new ActionListener() {
            //metodo q executa quando clica
            public void actionPerformed(ActionEvent e) {

                //pega os dados dgitados
                String matricula = txtMatricula.getText();
                String nome = txtNome.getText();
                String email = txtEmail.getText();
                String cargo = txtCargo.getText();
                String turma = txtTurma.getText();
                String setor = txtSetor.getText();

                //pra nao deixar eniar vazio
                if (matricula.isEmpty() || nome.isEmpty() || email.isEmpty() || cargo.isEmpty() || turma.isEmpty() || setor.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Preencha todos os campos!");
                    return;
                }

                JOptionPane.showMessageDialog(null, "Salvo!");
                
            }
           
        });

        //pra mostrar a janela visivel
        setVisible(true);
    }

}