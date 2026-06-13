package jogo.main;

import jogo.modelo.Alimento;
import jogo.modelo.Animal;
import jogo.modelo.Ave;
import jogo.modelo.Fera;
import jogo.service.GerenciadorJogo;
import jogo.execoes.AnimalTriste;

import java.util.Scanner;

/**
 * classe principal do jogo
 * @author Eyshla Muadi
 * @version 1.0
 */
public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GerenciadorJogo jogo = new GerenciadorJogo();

        System.out.println("--------------------------------------------------");
        System.out.println("   BEM-VINDO AO CYRPTOCRIATURAS: BATALHA & CUIDADO    ");
        System.out.println("--------------------------------------------------");

        String tipo = "";
        while (!tipo.equals("1") && !tipo.equals("2")) {
            System.out.print("Escolha o tipo do seu primeiro animal (1- Fera, 2- Ave): ");
            tipo = scanner.nextLine().trim();

            if (!tipo.equals("1") && !tipo.equals("2")) {
                System.out.println("Opção inválida! Você precisa digitar 1 para Fera ou 2 para Ave.\n");
            }
        }

        System.out.print("Dê um nome para o seu animal: ");
        String nome = scanner.nextLine();

        Animal pet = tipo.equals("2") ? new Ave(nome) : new Fera(nome);
        jogo.adicionarAnimal(pet);

        boolean executando = true;
        while (executando) {
            System.out.println("\n--- MENU PRINCIPAL ---");
            System.out.println("Status de " + pet.getNome() + ": ❤️ Vida: " + pet.getPontosVida() + "/" + pet.getVidaMaxima() + " | 😄 Humor: " + pet.getHumor() + "%");
            System.out.println("1. Alimentar e Cuidar (Aumentar Humor)");
            System.out.println("2. Entrar em Combate (Gasta Humor)");
            System.out.println("3. Utilizar Funcionalidade Extra (Item da Sorte)");
            System.out.println("4. Salvar Progresso");
            System.out.println("5. Sair");
            System.out.print("Escolha uma opção: ");

            String opcao = scanner.nextLine().trim();

            switch (opcao) {
                case "1":
                    System.out.println("\n--- DESPENSA DE ALIMENTOS ---");
                    for (String k : jogo.getDespensaAlimentos().keySet()) {
                        Alimento v = jogo.getDespensaAlimentos().get(k);
                        System.out.println(k + ". " + v.getNome() + " (+" + v.getBonusHumor() + " Humor)");
                    }

                    System.out.print("Escolha o Alimento: ");
                    String escolhaAlimento = scanner.nextLine().trim();

                    Alimento escolhido = jogo.getDespensaAlimentos().get(escolhaAlimento);
                    if (escolhido != null) {
                        try {
                            pet.alimentar(escolhido);
                        } catch (RuntimeException e) {
                            System.out.println("❌ Erro detectado: " + e.getMessage());
                        }
                    } else {
                        System.out.println("❌ Alimento inválido ou opção inexistente!");
                    }
                    break;

                case "2":
                    Animal inimigoSelvagem = new Fera("Lobo Selvagem");
                    try {
                        jogo.iniciarBatalha(pet, inimigoSelvagem);
                    } catch (AnimalTriste e) {
                        System.out.println("\n⚠️ NÃO FOI POSSÍVEL RECRUTAR PARA BATALHA: " + e.getMessage());
                    }
                    break;

                case "3":
                    jogo.ajustarHumorPorArquivo(pet);
                    break;

                case "4":
                    jogo.salvarProgresso();
                    break;

                case "5":
                    System.out.println("Saindo do jogo... Até logo!");
                    executando = false;
                    break;

                default:
                    System.out.println("❌ Opção de menu inválida! Tente novamente com um número de 1 a 5.");
            }
        }
        scanner.close();
    }
}