import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class VariaveisTipos {

    static class Personagem {
        String nome;
        String tipo;
        int vida;
        int turnosJogados;
        boolean defendendo;
        boolean usouPocao;

        Personagem(String nome, String tipo, int vida) {
            this.nome = nome;
            this.tipo = tipo;
            this.vida = Math.max(0, vida);
            this.turnosJogados = 0;
            this.defendendo = false;
            this.usouPocao = false;
        }

        int getVidaExibicao() {
            return Math.max(0, vida);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try (FileWriter texto = new FileWriter("personagem.txt", true)) {
            // Criação dos personagens
            System.out.println("=== 🎮 CRIE SEU PERSONAGEM ===");
            System.out.println("Jogador 1");
            System.out.print("Nome: ");
            String nome1 = scanner.nextLine();
            System.out.print("Tipo: ");
            String tipo1 = scanner.nextLine();
            System.out.print("Vida: ");
            int vida1 = scanner.nextInt();
            scanner.nextLine();

            System.out.println("Jogador 2");
            System.out.print("Nome: ");
            String nome2 = scanner.nextLine();
            System.out.print("Tipo: ");
            String tipo2 = scanner.nextLine();
            System.out.print("Vida: ");
            int vida2 = scanner.nextInt();
            scanner.nextLine();

            Personagem p1 = new Personagem(nome1, tipo1, vida1);
            Personagem p2 = new Personagem(nome2, tipo2, vida2);

            boolean vezJogador1 = true;

            while (p1.vida > 0 && p2.vida > 0) {
                Personagem atual = vezJogador1 ? p1 : p2;
                Personagem alvo = vezJogador1 ? p2 : p1;

                System.out.println("\n" + "=".repeat(50));
                System.out.println(">>> TURNO " + (atual.turnosJogados + 1) + " DE " + atual.nome.toUpperCase() + " <<<");
                System.out.print("Ação (atacar/defender/habilidade/pocao/sair): ");
                String acao = scanner.nextLine().toLowerCase();

                if (acao.equals("sair")) {
                    System.out.println("Obrigado por jogar!");
                    return;
                }

                // Aqui você implementa cada ação usando 'atual' e 'alvo'
                // Ex: atacar, defender, etc. (vou pular detalhes por brevidade)

                // Exemplo de ataque:
                if (acao.equals("atacar")) {
                    int dano = ((int)(Math.random() * 6) + 1) * ((int)(Math.random() * 6) + 1);
                    if (alvo.defendendo) {
                        dano /= 2;
                        alvo.defendendo = false;
                    }
                    alvo.vida -= dano;
                    atual.turnosJogados++;
                    vezJogador1 = !vezJogador1;
                }

                // Faça o mesmo para "defender", "pocao", "habilidade"...

                // Verifica vitória
                if (p1.vida <= 0 || p2.vida <= 0) break;

                try { Thread.sleep(800); } catch (InterruptedException e) { }
            }

            // Exibe resultado final
            System.out.println("\n" + "=".repeat(50));
            if (p1.vida <= 0 && p2.vida > 0) {
                System.out.println("🎉 VENCEDOR: " + p2.nome);
            } else if (p2.vida <= 0 && p1.vida > 0) {
                System.out.println("🎉 VENCEDOR: " + p1.nome);
            } else {
                System.out.println("☠️ EMPATE!");
            }

        } catch (IOException e) {
            System.err.println("Erro no arquivo: " + e.getMessage());
        }
        scanner.close();
    }
}
