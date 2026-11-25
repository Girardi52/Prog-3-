package lista8.ex6;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.ButtonGroup;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

// Exercício 6: negrito, itálico e tamanho da fonte
public class PreferenciasTexto extends JFrame {
    private JLabel texto = new JLabel("Texto de exemplo", JLabel.CENTER);
    private JCheckBox negrito = new JCheckBox("Negrito");
    private JCheckBox italico = new JCheckBox("Itálico");
    private JRadioButton pequeno = new JRadioButton("Pequeno");
    private JRadioButton medio = new JRadioButton("Médio", true);
    private JRadioButton grande = new JRadioButton("Grande");

    public PreferenciasTexto() {
        super("Preferências de texto");

        // O ButtonGroup permite marcar só um tamanho por vez
        ButtonGroup tamanhos = new ButtonGroup();
        tamanhos.add(pequeno);
        tamanhos.add(medio);
        tamanhos.add(grande);

        JPanel controles = new JPanel(new FlowLayout());
        controles.add(negrito);
        controles.add(italico);
        controles.add(pequeno);
        controles.add(medio);
        controles.add(grande);

        negrito.addActionListener(e -> atualizarFonte());
        italico.addActionListener(e -> atualizarFonte());
        pequeno.addActionListener(e -> atualizarFonte());
        medio.addActionListener(e -> atualizarFonte());
        grande.addActionListener(e -> atualizarFonte());

        add(texto, BorderLayout.CENTER);
        add(controles, BorderLayout.SOUTH);
        atualizarFonte();

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(480, 180);
        setLocationRelativeTo(null);
    }

    private void atualizarFonte() {
        int estilo = Font.PLAIN;
        if (negrito.isSelected()) {
            estilo += Font.BOLD;
        }
        if (italico.isSelected()) {
            estilo += Font.ITALIC;
        }

        int tamanho = 20;
        if (pequeno.isSelected()) {
            tamanho = 12;
        } else if (grande.isSelected()) {
            tamanho = 32;
        }
        texto.setFont(new Font("SansSerif", estilo, tamanho));
    }

    public static void main(String[] args) {
        new PreferenciasTexto().setVisible(true);
    }
}
