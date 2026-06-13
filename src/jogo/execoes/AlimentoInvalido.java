package jogo.execoes;

/**
 * exeção qunado o alimento é invalido ou estragado
 * @author Eyshla Muadi
 * @version 1.0
 */
public class AlimentoInvalido extends RuntimeException {
    /**
     * Construtor da exceção com uma mensagem detalhada
     * @param mensagem Texto descritivo sobre o motivo do erro
     */
    public AlimentoInvalido(String  mensagem ) {
        super( mensagem );
    }
}