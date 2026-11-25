package lista8.ex7;

import java.awt.FlowLayout;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

// Exercício 7: barra de menu com submenu e confirmação de saída
public class MenuAplicacao extends JFrame {
    private JTextField escolhido = new JTextField(25);

    public MenuAplicacao() {
        super("Menu de aplicação");
        setLayout(new FlowLayout());
        escolhido.setEditable(false);
        add(escolhido);

        // Abrir é um submenu: um JMenu dentro de outro JMenu
        JMenu abrir = new JMenu("Abrir");
        abrir.add(criarItem("Arquivo de texto"));
        abrir.add(criarItem("Imagem"));

        JMenuItem sair = criarItem("Sair");
        sair.addActionListener(e -> confirmarSaida());

        JMenu arquivo = new JMenu("Arquivo");
        arquivo.add(criarItem("Novo"));
        arquivo.add(abrir);
        arquivo.addSeparator();
        arquivo.add(sair);

        JMenu ajuda = new JMenu("Ajuda");
        ajuda.add(criarItem("Sobre"));

        JMenuBar barra = new JMenuBar();
        barra.add(arquivo);
        barra.add(ajuda);
        setJMenuBar(barra);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(380, 160);
        setLocationRelativeTo(null);
    }

    // Todo item mostra o próprio nome no campo de texto ao ser clicado
    private JMenuItem criarItem(String nome) {
        JMenuItem item = new JMenuItem(nome);
        item.addActionListener(e -> escolhido.setText("Item escolhido: " + nome));
        return item;
    }

    private void confirmarSaida() {
        int resposta = JOptionPane.showConfirmDialog(this, "Deseja realmente sair?",
                "Sair", JOptionPane.YES_NO_OPTION);
        if (resposta == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new MenuAplicacao().setVisible(true);
    }
}
