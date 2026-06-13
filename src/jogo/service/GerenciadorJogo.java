package jogo.service;

import jogo.modelo.Animal;
import jogo.modelo.Alimento;
import jogo.execoes.AnimalTriste;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * gerencia a lógica central do jogo
 * @author Eyshla Muadi
 * @version 1.0
 */
public class GerenciadorJogo {
    private List<Animal> meusAnimais;
    private Map<String, Alimento> despensaAlimentos;
    private static final String ARQUIVO_SAVE = "save_jogo.txt";

    /**
     * instancia as coleções de dados e chama a inicialização dos itens padrão
     */
    public GerenciadorJogo() {
        this.meusAnimais = new ArrayList<>();
        this.despensaAlimentos = new HashMap<>();
        inicializarDespensa();
    }
    /**
     * popula a despensa com o mapa de alimentos padrão
     */
    private void inicializarDespensa() {
        despensaAlimentos.put("1", new Alimento("Carne Premium", 30));
        despensaAlimentos.put("2", new Alimento("Fruta Silvestre", 15));
        despensaAlimentos.put("3", new Alimento("Ração Básica", 5));
    }

    /**
     * adiciona um novo animal à lista de criaturas do jogador
     * @param a O animal registrado
     */
    public void adicionarAnimal(Animal a) {
        this.meusAnimais.add(a);
    }

    /**
     * retorna a lista com todos os animais registados.
     * @return List contendo os animais.
     */
    public List<Animal> getMeusAnimais() {
        return this.meusAnimais;
    }

    /**
     * retorna o mapa da despensa com os ids e alimentos associados.
     * @return Map indexado por String de opções.
     */
    public Map<String, Alimento> getDespensaAlimentos() {
        return this.despensaAlimentos;
    }

    /**
     * executa o loop de combate por turnos entre o pet do jogador e um oponente selvagem
     * @param jogador O animal usuario
     * @param inimigo O oponente selvagem instanciado para o combate
     * @throws AnimalTriste se o humor do animal for inferior a 20% ao tentar lutar
     */
    public void iniciarBatalha(Animal jogador, Animal inimigo) throws AnimalTriste {
        if (jogador.getHumor() < 20) {
            throw new AnimalTriste("O seu " + jogador.getNome() + " sentou no chão e começou a chorar. Ele se recusa a lutar com humor tão baixo!");
        }

        int humorAntesDaBatalha = jogador.getHumor();
        jogador.setHumor(Math.max(0, humorAntesDaBatalha - 25));

        System.out.println("\n=== ⚔️ INÍCIO DO COMBATE ⚔️ ===");
        System.out.println("O esforço da batalha cansou " + jogador.getNome() + "! (Humor caiu de " + humorAntesDaBatalha + "% para " + jogador.getHumor() + "%)");
        System.out.println(jogador.getNome() + " VS " + inimigo.getNome());
        System.out.println(jogador.getNome() + " ruge alto: " + jogador.emitirSom());
        System.out.println("-------------------------------------------------");

        while (jogador.getPontosVida() > 0 && inimigo.getPontosVida() > 0) {
            jogador.atacar(inimigo);
            if (inimigo.getPontosVida() <= 0) {
                System.out.println("\n🏆 " + inimigo.getNome() + " desmaiou! Você venceu a batalha!");
                jogador.setHumor(Math.min(100, jogador.getHumor() + 15));
                System.out.println("A vitória animou seu pet! Humor final após o combate: " + jogador.getHumor() + "%");
                break;
            }

            inimigo.atacar(jogador);
            if (jogador.getPontosVida() <= 0) {
                System.out.println("\n💀 " + jogador.getNome() + " foi derrotado...");
                jogador.setHumor(Math.max(0, jogador.getHumor() - 10));
                System.out.println("Seu pet ficou triste com a derrota. Humor final após o combate: " + jogador.getHumor() + "%");
            }
        }

        jogador.restaurarVida();
    }

    /**
     * grava os atributos de progresso do animal em um arquivo de texto externo de salvaguarda.
     */
    public void salvarProgresso() {
        if (meusAnimais.isEmpty()) {
            System.out.println("Nenhum animal cadastrado para salvar.");
            return;
        }

        Animal principal = meusAnimais.get(0);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARQUIVO_SAVE))) {
            writer.write(principal.getNome() + "," + principal.getHumor());
            System.out.println("💾 Progresso salvo com sucesso em '" + ARQUIVO_SAVE + "'!");
        } catch (IOException e) {
            System.out.println("Erro ao salvar o progresso: " + e.getMessage());
        }
    }

    public void ajustarHumorPorArquivo(Animal pet) {
        try (BufferedReader reader = new BufferedReader(new FileReader("cheat.txt"))) {
            String linha = reader.readLine();
            if (linha != null && linha.trim().equalsIgnoreCase("FELICIDADE")) {
                pet.setHumor(100);
                System.out.println("✨ ITEM DA SORTE ATIVADO: Humor do " + pet.getNome() + " definido para 100%!");
            } else {
                System.out.println("❌ O arquivo cheat.txt existe, mas a palavra secreta está incorreta.");
            }
        } catch (FileNotFoundException e) {
            System.out.println("⚠️ Arquivo 'cheat.txt' não encontrado. Nenhuma alteração realizada.");
        } catch (IOException e) {
            System.out.println("❌ Erro ao ler o arquivo: " + e.getMessage());
        }
    }
}