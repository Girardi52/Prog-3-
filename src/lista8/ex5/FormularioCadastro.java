package lista8.ex5;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

// Exercício 5: formulário combinando GridLayout e FlowLayout
public class FormularioCadastro extends JFrame {
    private JTextField nome = new JTextField();
    private JTextField email = new JTextField();
    private JTextField telefone = new JTextField();

    public FormularioCadastro() {
        super("Cadastro");

        JPanel campos = new JPanel(new GridLayout(3, 2, 5, 5));
        campos.add(new JLabel("Nome:"));
        campos.add(nome);
        campos.add(new JLabel("E-mail:"));
        campos.add(email);
        campos.add(new JLabel("Telefone:"));
        campos.add(telefone);

        JButton salvar = new JButton("Salvar");
        JButton limpar = new JButton("Limpar");
        salvar.addActionListener(e -> salvar());
        limpar.addActionListener(e -> limpar());

        JPanel botoes = new JPanel(new FlowLayout());
        botoes.add(salvar);
        botoes.add(limpar);

        add(campos, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(350, 180);
        setLocationRelativeTo(null);
    }

    private void salvar() {
        JOptionPane.showMessageDialog(this, "Nome: " + nome.getText()
                + "\nE-mail: " + email.getText()
                + "\nTelefone: " + telefone.getText());
    }

    private void limpar() {
        nome.setText("");
        email.setText("");
        telefone.setText("");
    }

    public static void main(String[] args) {
        new FormularioCadastro().setVisible(true);
    }
}
