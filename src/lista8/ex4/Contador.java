package lista8.ex4;

import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

// Exercício 4: contador com +1, -1 e Zerar
public class Contador extends JFrame {
    private int valor = 0;
    private JLabel rotulo = new JLabel();
    private JButton mais = new JButton("+1");
    private JButton menos = new JButton("-1");
    private JButton zerar = new JButton("Zerar");

    public Contador() {
        super("Contador");
        setLayout(new FlowLayout());

        mais.addActionListener(e -> alterar(valor + 1));
        menos.addActionListener(e -> alterar(valor - 1));
        zerar.addActionListener(e -> alterar(0));

        add(rotulo);
        add(mais);
        add(menos);
        add(zerar);
        alterar(0);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(320, 100);
        setLocationRelativeTo(null);
    }

    private void alterar(int novoValor) {
        valor = novoValor;
        rotulo.setText("Valor: " + valor);
        menos.setEnabled(valor != 0); // desabilita o -1 quando o valor é 0
    }

    public static void main(String[] args) {
        new Contador().setVisible(true);
    }
}
