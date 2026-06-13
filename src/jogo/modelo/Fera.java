package jogo.modelo;

/**
 *especie de animal do tipo fera
 * @author Eyshla Muadi
 * @version 1.0
 */
public class Fera extends Animal {
    /**
     * cria uma fera com atributos específicos de alta resistência
     * @param nome Nome da fera.
     */
    public Fera(String nome) {
        super(nome, 120, 25);
    }

    /**
     * emite o som característico da fera
     * @return String com o som da fera
     */
    @Override
    public String emitirSom() {
        return "ROOOAAAR!";
    }
}