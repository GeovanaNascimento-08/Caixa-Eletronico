
import javax.swing.*;
import java.awt.*;

public class CaixaEletronicoGUI {

    static double saldo = 75262.97;
    static final String SENHA = "tecnologia";

    public static void main(String[] args) {
        JFrame janela = new JFrame("Caixa Eletrônico");
        janela.setSize(350, 300);
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setLocationRelativeTo(null);
        janela.setLayout(new GridLayout(5, 1, 10, 10));

        JLabel titulo = new JLabel("Selecione uma opção:", SwingConstants.CENTER);
        JButton btnSaldo = new JButton("1 - Consultar saldo");
        JButton btnDepositar = new JButton("2 - Depositar dinheiro");
        JButton btnSacar = new JButton("3 - Sacar dinheiro");
        JButton btnSair = new JButton("4 - Sair");

        janela.add(titulo);
        janela.add(btnSaldo);
        janela.add(btnDepositar);
        janela.add(btnSacar);
        janela.add(btnSair);

// 1 - Consultar saldo
        btnSaldo.addActionListener(e -> {
            if (senhaCorreta()) {
                JOptionPane.showMessageDialog(janela,
                        "Seu saldo é: " + String.format("%.2f", saldo));
            } else {
                JOptionPane.showMessageDialog(janela, "Senha incorreta");
            }
        });

// 2 - Depositar
        btnDepositar.addActionListener(e -> {
            if (!senhaCorreta()) {
                JOptionPane.showMessageDialog(janela, "Senha incorreta");
                return;
            }
            Double valor = lerValor(janela, "Valor do depósito:");
            if (valor != null && valor > 0) {
                saldo += valor;
                JOptionPane.showMessageDialog(janela,
                        "Depósito realizado! Novo saldo: " + String.format("%.2f", saldo));
            } else if (valor != null) {
                JOptionPane.showMessageDialog(janela, "Valor inválido");
            }
        });

// 3 - Sacar
        btnSacar.addActionListener(e -> {
            if (!senhaCorreta()) {
                JOptionPane.showMessageDialog(janela, "Senha incorreta");
                return;
            }
            Double valor = lerValor(janela, "Valor do saque:");
            if (valor == null) {
                return;
            }
            if (valor <= 0) {
                JOptionPane.showMessageDialog(janela, "Valor inválido");
            } else if (valor > saldo) {
                JOptionPane.showMessageDialog(janela, "Saldo insuficiente");
            } else {
                saldo -= valor;
                JOptionPane.showMessageDialog(janela,
                        "Saque realizado! Novo saldo: " + String.format("%.2f", saldo));
            }
        });

// 4 - Sair
        btnSair.addActionListener(e -> System.exit(0));

        janela.setVisible(true);
    }

    // Pede a senha e confere
    static boolean senhaCorreta() {
        String senha = JOptionPane.showInputDialog("Digite sua senha:");
        return senha != null && senha.equals(SENHA);
    }

    // Pede um valor numérico; devolve null se cancelar ou digitar errado
    static Double lerValor(Component pai, String mensagem) {
        String texto = JOptionPane.showInputDialog(pai, mensagem);
        if (texto == null) {
            return null;
        }
        try {
            return Double.parseDouble(texto.replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(pai, "Digite apenas números");
            return null;
        }
    }
}

