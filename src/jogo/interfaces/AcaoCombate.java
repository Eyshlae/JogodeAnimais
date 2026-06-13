package jogo.interfaces;

import jogo.modelo.Animal;

/**
 * interface para definir o que pode acontecer no combate
 * @author Eyshla Muadi
 * @version 1.0
 */
public interface AcaoCombate {
    /**
     * ataque contra o animal alvo
     * @param alvo o animal adversário vai receber dano de ataque
     */
    void atacar(Animal alvo);
}