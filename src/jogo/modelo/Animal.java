package jogo.modelo;

import jogo.interfaces.AcaoCombate;
import jogo.execoes.AlimentoInvalido;

/**
 * classe para todos os animais do jogo
 * @author Eyshla Muadi
 * @version 1.0
 */
public abstract class Animal implements AcaoCombate {
    private String nome;
    private int nivel;
    protected int pontosVida;
    protected int vidaMaxima;
    protected int forcaBase;
    private int humor;

    /**
     * construtor para inicializar os atributos do animal.
     * @param nome nome do animal.
     * @param pontosVida quantidade inicial e máxima de pontos de vida
     * @param forcaBase valor base do dano de ataque
     */
    public Animal(String nome, int pontosVida, int forcaBase) {
        this.nome = nome;
        this.vidaMaxima = pontosVida;
        this.pontosVida = pontosVida;
        this.forcaBase = forcaBase;
        this.nivel = 1;
        this.humor = 60;
    }

    /**
     * alimenta o animal incrementando o seu humor atual
     * @param alimento o objeto do alimento fornecido
     * @throws AlimentoInvalido Se o bónus do alimento for negativo
     */
    public void alimentar(Alimento alimento) {
        if (alimento.getBonusHumor() < 0) {
            throw new AlimentoInvalido("Este alimento está estragado!");
        }
        this.humor = Math.min(100, this.humor + alimento.getBonusHumor());
        System.out.println(nome + " comeu " + alimento.getNome() + ". Humor atual: " + humor + "%");
    }

    /**
     * @return int
     */
    public int calcularForcaReal() {
        if (this.humor > 75) {
            System.out.println("🔥 " + nome + " está muito feliz e motivado! Bónus de Atributo aplicado!");
            return (int) (this.forcaBase * 1.5);
        } else if (this.humor < 40) {
            System.out.println("💤 " + nome + " está de mau humor e cansado... Seus ataques estão fracos.");
            return (int) (this.forcaBase * 0.6);
        }
        return this.forcaBase;
    }

    /**
     * @return String
     */
    public abstract String emitirSom();

    /**
     * executa a ação de ataque baseada na força mudada
     * @param alvo a animal adversário que vai sofrer dano
     */
    @Override
    public void atacar(Animal alvo) {
        int dano = this.calcularForcaReal();
        alvo.setPontosVida(alvo.getPontosVida() - dano);
        System.out.println(this.nome + " ataca " + alvo.getNome() + " causando " + dano + " de dano!");
    }

    public String getNome() {
        return nome; }
    public int getHumor() {
        return humor; }
    public void setHumor(int humor) {
        this.humor = Math.max(0, Math.min(100, humor)); }
    public int getPontosVida() {
        return pontosVida; }
    public void setPontosVida(int pontosVida) {
        this.pontosVida = Math.max(0, pontosVida); }
    public int getVidaMaxima() {
        return vidaMaxima; }


    public void restaurarVida() { this.pontosVida = this.vidaMaxima; }
}