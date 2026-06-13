package jogo.execoes;

/**
 * exceção checada quando o animal se recusa a batalhar
 * @author Eyshla Muadi
 * @version 1.0
 */
public class AnimalTriste extends Exception {
    /**
     * construtor com mensagem detalhada
     * @param mensagem Texto descritivo sobre o motivo do erro.
     */
    public AnimalTriste(String mensagem ) {
        super( mensagem );
    }
}