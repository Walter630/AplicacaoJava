import java.util.Scanner;
import java.io.IOException;
import java.io.FileWriter;

public class VariaveisTipos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FileWriter texto = null;

        try {
            texto = new FileWriter("personagem.txt", true);

            System.out.println("=== 🎮 CRIE SEU PERSONAGEM ===");
            System.out.println("Jogador 1");
            System.out.print("Digite o nome do personagem: ");
            String nome = scanner.nextLine();

            System.out.print("Digite o tipo do personagem: ");
            String tipo = scanner.nextLine();

            System.out.print("Digite a vida do personagem: ");
            int vida = scanner.nextInt();
            scanner.nextLine(); // consome a quebra de linha
            int turno = 0;

            System.out.println("=== 🎮 CRIE SEU PERSONAGEM ===");
            System.out.println("Jogador 2");
            System.out.print("Digite o nome do personagem: ");
            String nome2 = scanner.nextLine();

            System.out.print("Digite o tipo do personagem: ");
            String tipo2 = scanner.nextLine();

            System.out.print("Digite a vida do personagem: ");
            int vida2 = scanner.nextInt();
            scanner.nextLine(); // consome a quebra de linha
            int turno2 = 0;

            boolean defender1 = false;
            boolean defender2 = false;
            boolean vezJogador1 = true;
            boolean usouPocao1 = false;
            boolean usouPocao2 = false;

            while (vida > 0 && vida2 > 0) {
                String jogadorAtual = vezJogador1 ? nome : nome2;
                String alvo = vezJogador1 ? nome2 : nome;
                int turnoAtual = vezJogador1 ? turno : turno2;

                System.out.println("\n" + "=".repeat(50));
                System.out.println(">>> TURNO " + (turnoAtual + 1) + " DE " + jogadorAtual.toUpperCase() + " <<<");
                System.out.println("Escolha sua ação:");
                System.out.println("   atacar     → ataque normal");
                System.out.println("   defender   → reduz dano do próximo ataque");
                System.out.println("   habilidade → usa habilidade especial (a cada 3 turnos)");
                System.out.println("   pocao      → cura/estamina/dano (1 uso por jogador)");
                System.out.println("   sair       → sai do combate");
                System.out.println("  Alvo: " + alvo);
                System.out.print("Sua escolha: ");
                String acao = scanner.nextLine().toLowerCase();

                if (acao.equals("pocao")) {
                    if (vezJogador1 && usouPocao1) {
                        System.out.println("❌ " + nome + " já usou sua poção! Escolha outra ação.");
                        continue;
                    } else if (!vezJogador1 && usouPocao2) {
                        System.out.println("❌ " + nome2 + " já usou sua poção! Escolha outra ação.");
                        continue;
                    }

                    System.out.println("1. cura: recupera vida");
                    System.out.println("2. estamina: recupera vida (outro nome, mesmo efeito)");
                    System.out.println("3. dano: sofre dano (poção envenenada!)");
                    System.out.println("Escolha sua poção: ");
                    int pocoes = scanner.nextInt();
                    scanner.nextLine();

                    if (vezJogador1) {
                        switch (pocoes) {
                            case 1:
                                int cura = (int) (Math.random() * 6) + 1;
                                vida += cura;
                                System.out.println("❤️ " + nome + " curou " + cura + " pontos de vida!");
                                break;
                            case 2:
                                int estamina = (int) (Math.random() * 6) + 1;
                                vida += estamina;
                                System.out.println("⚡ " + nome + " recuperou " + estamina + " de estamina!");
                                break;
                            case 3:
                                int dano = (int) (Math.random() * 6) + 1;
                                vida -= dano;
                                System.out.println("💀 " + nome + " sofreu " + dano + " de dano da poção envenenada!");
                                break;
                            default:
                                System.out.println("Ação inválida. Tente novamente.");
                                continue;
                        }
                        System.out.println("❤️ Vida de " + nome + ": " + (vida < 0 ? 0 : vida));
                    } else {
                        switch (pocoes) {
                            case 1:
                                int cura = (int) (Math.random() * 6) + 1;
                                vida2 += cura;
                                System.out.println("❤️ " + nome2 + " curou " + cura + " pontos de vida!");
                                break;
                            case 2:
                                int estamina = (int) (Math.random() * 6) + 1;
                                vida2 += estamina;
                                System.out.println("⚡ " + nome2 + " recuperou " + estamina + " de estamina!");
                                break;
                            case 3:
                                int dano = (int) (Math.random() * 6) + 1;
                                vida2 -= dano;
                                System.out.println("💀 " + nome2 + " sofreu " + dano + " de dano da poção envenenada!");
                                break;
                            default:
                                System.out.println("Ação inválida. Tente novamente.");
                                continue;
                        }
                        System.out.println("❤️ Vida de " + nome2 + ": " + (vida2 < 0 ? 0 : vida2));
                    }

                    // Marca que usou a poção
                    if (vezJogador1) {
                        usouPocao1 = true;
                    } else {
                        usouPocao2 = true;
                    }

                    // Salva no histórico
                    if (texto != null) {
                        texto.write("Turno: " + turnoAtual + "\n");
                        texto.write("Jogador: " + jogadorAtual + "\n");
                        texto.write("Ação: usou poção tipo " + pocoes + "\n");
                        texto.write("Vida " + nome + ": " + vida + "\n");
                        texto.write("Vida " + nome2 + ": " + vida2 + "\n");
                        texto.write("--------------------------\n\n");
                    }

                    // Avança turno
                    turnoAtual++;
                    if (vezJogador1) turno = turnoAtual; else turno2 = turnoAtual;
                    vezJogador1 = !vezJogador1;

                } else if (acao.equals("atacar")) {
                    int dado = (int) (Math.random() * 6) + 1;
                    int multiplicador = (int) (Math.random() * 6) + 1;
                    int dano = dado * multiplicador;

                    // Aplica defesa se o ALVO estiver defendendo
                    if (vezJogador1) {
                        if (defender2) {
                            dano = dano / 2;
                            System.out.println("🛡️ " + nome2 + " defendeu! Dano reduzido para " + dano);
                            defender2 = false; // consome a defesa
                        }
                        vida2 -= dano;
                        System.out.println("💥 " + nome + " atacou " + nome2 + " com " + dano + " de dano!");
                    } else {
                        if (defender1) {
                            dano = dano / 2;
                            System.out.println("🛡️ " + nome + " defendeu! Dano reduzido para " + dano);
                            defender1 = false;
                        }
                        vida -= dano;
                        System.out.println("💥 " + nome2 + " atacou " + nome + " com " + dano + " de dano!");
                    }

                    // Salva no histórico
                    if (texto != null) {
                        texto.write("Turno: " + turnoAtual + "\n");
                        texto.write("Jogador: " + jogadorAtual + "\n");
                        texto.write("Ação: atacar\n");
                        texto.write("Dano causado: " + dano + "\n");
                        texto.write("Vida " + nome + ": " + vida + "\n");
                        texto.write("Vida " + nome2 + ": " + vida2 + "\n");
                        texto.write("--------------------------\n\n");
                    }

                    System.out.println("🎲 Dado: " + dado + " | Multiplicador: " + multiplicador + " | Dano: " + dano);
                    System.out.println("❤️ Vida de " + nome + ": " + (vida < 0 ? 0 : vida));
                    System.out.println("❤️ Vida de " + nome2 + ": " + (vida2 < 0 ? 0 : vida2));

                    // Avança turno
                    turnoAtual++;
                    if (vezJogador1) turno = turnoAtual; else turno2 = turnoAtual;
                    vezJogador1 = !vezJogador1;

                } else if (acao.equals("defender")) {
                    if (vezJogador1) {
                        defender1 = true;
                        System.out.println("🛡️ " + nome + " entrou em posição defensiva!");
                    } else {
                        defender2 = true;
                        System.out.println("🛡️ " + nome2 + " entrou em posição defensiva!");
                    }

                    // Salva no histórico
                    if (texto != null) {
                        texto.write("Turno: " + turnoAtual + "\n");
                        texto.write("Jogador: " + jogadorAtual + "\n");
                        texto.write("Ação: defender\n");
                        texto.write("Vida " + nome + ": " + vida + "\n");
                        texto.write("Vida " + nome2 + ": " + vida2 + "\n");
                        texto.write("--------------------------\n\n");
                    }

                    // Avança turno
                    turnoAtual++;
                    if (vezJogador1) turno = turnoAtual; else turno2 = turnoAtual;
                    vezJogador1 = !vezJogador1;

                } else if (acao.equals("habilidade")) {
                    if (turnoAtual % 3 == 0 && turnoAtual > 0) {
                        int dado = (int) (Math.random() * 6) + 1;
                        int multiplicador = (int) (Math.random() * 10) + 1;
                        int dano = dado * multiplicador;

                        if (vezJogador1) {
                            vida2 -= dano;
                            System.out.println("✨ HABILIDADE ESPECIAL! " + nome + " causou " + dano + " de dano em " + nome2 + "!");
                        } else {
                            vida -= dano;
                            System.out.println("✨ HABILIDADE ESPECIAL! " + nome2 + " causou " + dano + " de dano em " + nome + "!");
                        }

                        System.out.println("❤️ Vida de " + nome + ": " + (vida < 0 ? 0 : vida));
                        System.out.println("❤️ Vida de " + nome2 + ": " + (vida2 < 0 ? 0 : vida2));

                        // Salva no histórico
                        if (texto != null) {
                            texto.write("Turno: " + turnoAtual + "\n");
                            texto.write("Jogador: " + jogadorAtual + "\n");
                            texto.write("Ação: habilidade\n");
                            texto.write("Dano causado: " + dano + "\n");
                            texto.write("Vida " + nome + ": " + vida + "\n");
                            texto.write("Vida " + nome2 + ": " + vida2 + "\n");
                            texto.write("--------------------------\n\n");
                        }

                        // Avança turno
                        turnoAtual++;
                        if (vezJogador1) turno = turnoAtual; else turno2 = turnoAtual;
                    } else {
                        System.out.println("❌ Habilidade só disponível a cada 3 turnos! Turno atual: " + (turnoAtual + 1));
                        continue;
                    }

                    vezJogador1 = !vezJogador1;

                } else if (acao.equals("sair")) {
                    System.out.println("\nObrigado por jogar! 🎮");
                    break;
                } else {
                    System.out.println("Ação inválida! Tente novamente.");
                    continue;
                }

                // Verifica derrota após ação
                if (vida <= 0) {
                    System.out.println("\n💀 " + nome + " foi derrotado!");
                    break;
                }
                if (vida2 <= 0) {
                    System.out.println("\n💀 " + nome2 + " foi derrotado!");
                    break;
                }

                // Pausa dramática
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }

            }

            // --- RESULTADO FINAL ---
            System.out.println("\n" + "=".repeat(50));
            System.out.println("=== 🏆 RESULTADO FINAL ===");
            if (vida <= 0 && vida2 > 0) {
                System.out.println("🎉 VENCEDOR: " + nome2 + "!");
            } else if (vida2 <= 0 && vida > 0) {
                System.out.println("🎉 VENCEDOR: " + nome + "!");
            } else if (vida <= 0 && vida2 <= 0) {
                System.out.println("☠️ EMPATE! Ambos foram derrotados!");
            }

            scanner.close();
            System.out.println("\nObrigado por jogar! ⚔️");

        } catch (IOException e) {
            System.err.println("Erro ao trabalhar com o arquivo: " + e.getMessage());
        } finally {
            if (texto != null) {
                try {
                    texto.close();
                } catch (IOException e) {
                    System.err.println("Erro ao fechar o arquivo: " + e.getMessage());
                }
            }
        }
    }
}