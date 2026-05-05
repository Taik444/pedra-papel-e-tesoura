package projetos;
import javax.swing.JOptionPane;
import java.util.Random;

public class PEdraPapelTesoura {
    public static void main(String[] args) {
        int pontosJogador = 0;
        int pontosComputador = 0;
        int jogarNovamente;

        do {
            Random random = new Random();
            int computador = random.nextInt(3) + 1;

            int jogador = Integer.parseInt(
                JOptionPane.showInputDialog(
                    "Escolha:\n1 - Pedra\n2 - Papel\n3 - Tesoura"
                )
            );
            String escolhaJogador = "";
            String escolhaComputador = "";
            if (jogador == 1) escolhaJogador = "Pedra";
            else if (jogador == 2) escolhaJogador = "Papel";
            else escolhaJogador = "Tesoura";
            if (computador == 1) escolhaComputador = "Pedra";
            else if (computador == 2) escolhaComputador = "Papel";
            else escolhaComputador = "Tesoura";

            String resultado;
            if (jogador == computador) {
                resultado = "Empate!";
            }
            else if (
                (jogador == 1 && computador == 3) ||
                (jogador == 2 && computador == 1) ||
                (jogador == 3 && computador == 2)
            ) {
                resultado = "Você ganhou!";
                pontosJogador++;
            }
            else {
                resultado = "Computador ganhou!";
                pontosComputador++;
            }

            JOptionPane.showMessageDialog(null,
                "Você escolheu: " + escolhaJogador +
                "\nComputador escolheu: " + escolhaComputador +
                "\nResultado: " + resultado +
                "\n\nPlacar:" +
                "\nVocê: " + pontosJogador +
                "\nComputador: " + pontosComputador
            );

            jogarNovamente = JOptionPane.showConfirmDialog(
                null,
                "Quer jogar novamente?"
            );

        } while (jogarNovamente == JOptionPane.YES_OPTION);

        JOptionPane.showMessageDialog(null, 
            "Jogo finalizado!\nPlacar final:\nVocê: " + pontosJogador +
            "\nComputador: " + pontosComputador);
    }
}