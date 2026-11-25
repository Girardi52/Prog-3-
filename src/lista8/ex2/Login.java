package lista8.ex2;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

// Exercício 2: tela de login
public class Login extends JFrame {
    private JTextField campoUsuario = new JTextField();
    private JPasswordField campoSenha = new JPasswordField(); // esconde os caracteres

    public Login() {
        super("Login");
        setLayout(new GridLayout(3, 2, 5, 5));

        JButton entrar = new JButton("Entrar");
        entrar.addActionListener(e -> entrar());

        add(new JLabel("Usuário:"));
        add(campoUsuario);
        add(new JLabel("Senha:"));
        add(campoSenha);
        add(new JLabel(""));
        add(entrar);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 140);
        setLocationRelativeTo(null);
    }

    private void entrar() {
        String usuario = campoUsuario.getText().trim();
        if (usuario.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Digite o usuário.");
        } else {
            JOptionPane.showMessageDialog(this, "Bem-vindo(a), " + usuario + "!");
        }
    }

    public static void main(String[] args) {
        new Login().setVisible(true);
    }
}
