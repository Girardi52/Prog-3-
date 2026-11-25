package lista8.ex3;

import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

// Exercício 3: calculadora com JComboBox e JCheckBox
public class Calculadora extends JFrame {
    private JTextField campo1 = new JTextField();
    private JTextField campo2 = new JTextField();
    private JComboBox<String> operacoes = new JComboBox<>(
            new String[] { "Somar", "Subtrair", "Multiplicar", "Dividir" });
    private JCheckBox mostrarJanela = new JCheckBox("Mostrar em janela");
    private JLabel resultado = new JLabel("Resultado: ");

    public Calculadora() {
        super("Calculadora");
        setLayout(new GridLayout(5, 2, 5, 5));

        JButton calcular = new JButton("Calcular");
        calcular.addActionListener(e -> calcular());

        add(new JLabel("Primeiro número:"));
        add(campo1);
        add(new JLabel("Segundo número:"));
        add(campo2);
        add(new JLabel("Operação:"));
        add(operacoes);
        add(mostrarJanela);
        add(calcular);
        add(resultado);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(360, 220);
        setLocationRelativeTo(null);
    }

    static double operar(double a, double b, String operacao) {
        switch (operacao) {
            case "Somar":
                return a + b;
            case "Subtrair":
                return a - b;
            case "Multiplicar":
                return a * b;
            default:
                // Com double, dividir por zero não gera erro sozinho, então lançamos
                if (b == 0) {
                    throw new ArithmeticException("Não é possível dividir por zero.");
                }
                return a / b;
        }
    }

    private void calcular() {
        try {
            double a = Double.parseDouble(campo1.getText().trim().replace(",", "."));
            double b = Double.parseDouble(campo2.getText().trim().replace(",", "."));
            String texto = "Resultado: " + operar(a, b, (String) operacoes.getSelectedItem());

            resultado.setText(texto);
            if (mostrarJanela.isSelected()) {
                JOptionPane.showMessageDialog(this, texto);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Digite números válidos nos dois campos.");
        } catch (ArithmeticException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public static void main(String[] args) {
        new Calculadora().setVisible(true);
    }
}
