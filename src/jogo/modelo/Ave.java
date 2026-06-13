package jogo.modelo;

public class Ave extends Animal {
    public Ave(String nome) {
        super(nome, 80, 35); // Menos vida, mais força base
    }

    @Override
    public String emitirSom() {
        return "PQPWIIIE!";
    }
}