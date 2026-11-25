package lista8.ex1;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

// Exercício 1: janela de boas-vindas com botão Fechar
public class BoasVindas extends JFrame {
    public BoasVindas() {
        super("Minha primeira janela");
        setLayout(new FlowLayout());

        JButton fechar = new JButton("Fechar");
        fechar.addActionListener(e -> dispose()); // dispose() fecha a janela

        add(new JLabel("Bem-vindo à aula de Programação III!"));
        add(fechar);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(320, 120);
        setLocationRelativeTo(null); // centraliza na tela
    }

    public static void main(String[] args) {
        new BoasVindas().setVisible(true);
    }
}
