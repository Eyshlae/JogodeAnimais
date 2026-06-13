package jogo.modelo;

/**
 *classe de alimento que altera o humor do animal
 * @author Eyshla Muadi
 * @version 1.0
 */
public class Alimento {
    private String nome;
    private int bonusHumor;

    /**
     * construtor da classe Alimento
     * @param nome nome do alimento
     * @param bonusHumor valor de humor que este alimento restaura
     */
    public Alimento(String nome, int bonusHumor) {
        this.nome = nome;
        this.bonusHumor = bonusHumor;
    }

    /**
     * nome do alimento
     * @return String com o nome
     */
    public String getNome() { return nome; }

    /**
     * bonus de humor do alimento
     * @return int com o valor do bónus
     */
    public int getBonusHumor() { return bonusHumor; }
}