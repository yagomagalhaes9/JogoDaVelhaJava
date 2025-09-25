import javax.swing.*;
import java.awt.*;

public class JogoDaVelhaSwing extends JFrame {
    private JButton[][] botoes = new JButton[3][3];
    private JLabel placarLabel, rodadaLabel;
    private int vitoriasX = 0, vitoriasO = 0, empates = 0, rodada = 1;
    private String jogadorX = "Jogador X", jogadorO = "Jogador O";
    private boolean vezDoX = true;

    public JogoDaVelhaSwing() {
        setTitle("Jogo da Velha");
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Tela inicial (com dark mode)
        JPanel startPanel = new JPanel(new BorderLayout());
        startPanel.setBackground(new Color(30, 30, 30));

        JButton btnIniciar = new JButton("Iniciar Jogo");
        btnIniciar.setFont(new Font("Arial", Font.BOLD, 20));
        btnIniciar.setBackground(new Color(50, 50, 50));
        btnIniciar.setForeground(Color.WHITE);

        JPanel centerPanel = new JPanel(new GridBagLayout()); // centralização real
        centerPanel.setBackground(new Color(30, 30, 30));
        centerPanel.add(btnIniciar);

        startPanel.add(centerPanel, BorderLayout.CENTER);
        add(startPanel);

        btnIniciar.addActionListener(e -> {
            jogadorX = JOptionPane.showInputDialog(this, "Nome do Jogador X:");
            if (jogadorX == null || jogadorX.isEmpty()) jogadorX = "Jogador X";

            jogadorO = JOptionPane.showInputDialog(this, "Nome do Jogador O:");
            if (jogadorO == null || jogadorO.isEmpty()) jogadorO = "Jogador O";

            getContentPane().removeAll();
            iniciarJogo();
            revalidate();
            repaint();
        });

        setVisible(true);
    }

    private void iniciarJogo() {
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(30, 30, 30));

        // Tabuleiro
        JPanel painelTabuleiro = new JPanel(new GridLayout(3, 3));
        painelTabuleiro.setBackground(new Color(30, 30, 30));
        Font fonte = new Font("Arial", Font.BOLD, 48);

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                botoes[i][j] = new JButton("");
                botoes[i][j].setFont(fonte);
                botoes[i][j].setFocusPainted(false);
                botoes[i][j].setBackground(new Color(50, 50, 50));
                botoes[i][j].setForeground(Color.WHITE);
                int finalI = i, finalJ = j;
                botoes[i][j].addActionListener(e -> jogar(finalI, finalJ));
                painelTabuleiro.add(botoes[i][j]);
            }
        }

        // Informações
        JPanel painelInfo = new JPanel(new GridLayout(3, 1));
        painelInfo.setBackground(new Color(30, 30, 30));

        placarLabel = new JLabel(getTextoPlacar(), SwingConstants.CENTER);
        placarLabel.setForeground(Color.WHITE);

        rodadaLabel = new JLabel("Rodada: " + rodada, SwingConstants.CENTER);
        rodadaLabel.setForeground(Color.WHITE);

        JButton btnReiniciar = new JButton("Reiniciar Jogo");
        btnReiniciar.setBackground(new Color(50, 50, 50));
        btnReiniciar.setForeground(Color.WHITE);
        btnReiniciar.addActionListener(e -> reiniciarJogo());

        painelInfo.add(placarLabel);
        painelInfo.add(rodadaLabel);
        painelInfo.add(btnReiniciar);

        add(painelTabuleiro, BorderLayout.CENTER);
        add(painelInfo, BorderLayout.SOUTH);
    }

    private void jogar(int i, int j) {
        if (!botoes[i][j].getText().equals("")) return;

        if (vezDoX) {
            botoes[i][j].setText("X");
            botoes[i][j].setForeground(Color.RED);
        } else {
            botoes[i][j].setText("O");
            botoes[i][j].setForeground(Color.CYAN);
        }

        if (verificarVencedor()) {
            if (vezDoX) {
                vitoriasX++;
                JOptionPane.showMessageDialog(this, jogadorX + " venceu!");
            } else {
                vitoriasO++;
                JOptionPane.showMessageDialog(this, jogadorO + " venceu!");
            }
            proximaRodada();
        } else if (tabuleiroCheio()) {
            empates++;
            JOptionPane.showMessageDialog(this, "Empate!");
            proximaRodada();
        } else {
            vezDoX = !vezDoX;
        }
    }

    private boolean verificarVencedor() {
        for (int i = 0; i < 3; i++) {
            if (!botoes[i][0].getText().equals("") &&
                botoes[i][0].getText().equals(botoes[i][1].getText()) &&
                botoes[i][1].getText().equals(botoes[i][2].getText())) return true;

            if (!botoes[0][i].getText().equals("") &&
                botoes[0][i].getText().equals(botoes[1][i].getText()) &&
                botoes[1][i].getText().equals(botoes[2][i].getText())) return true;
        }

        if (!botoes[0][0].getText().equals("") &&
            botoes[0][0].getText().equals(botoes[1][1].getText()) &&
            botoes[1][1].getText().equals(botoes[2][2].getText())) return true;

        if (!botoes[0][2].getText().equals("") &&
            botoes[0][2].getText().equals(botoes[1][1].getText()) &&
            botoes[1][1].getText().equals(botoes[2][0].getText())) return true;

        return false;
    }

    private boolean tabuleiroCheio() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (botoes[i][j].getText().equals("")) return false;
            }
        }
        return true;
    }

    private void proximaRodada() {
        rodada++;
        atualizarLabels();
        limparTabuleiro();
        vezDoX = true;
    }

    private void reiniciarJogo() {
        vitoriasX = 0;
        vitoriasO = 0;
        empates = 0;
        rodada = 1;
        atualizarLabels();
        limparTabuleiro();
        vezDoX = true;
    }

    private void limparTabuleiro() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                botoes[i][j].setText("");
                botoes[i][j].setForeground(Color.WHITE);
            }
        }
    }

    private void atualizarLabels() {
        placarLabel.setText(getTextoPlacar());
        rodadaLabel.setText("Rodada: " + rodada);
    }

    private String getTextoPlacar() {
        return jogadorX + " (X): " + vitoriasX +
               " | " + jogadorO + " (O): " + vitoriasO +
               " | Empates: " + empates;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(JogoDaVelhaSwing::new);
    }
}
