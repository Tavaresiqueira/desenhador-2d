package reta;

import ponto.Ponto;

/**
 * Implementa um retângulo matemático.
 * 
 * @author Carolina Olmos, Deborah Saad, Joao Pedro Siqueira
 * @version 20250826
 */
public class Retangulo {
    private Ponto p1; // Canto superior esquerdo
    private Ponto p2; // Canto inferior direito

    /**
     * Construtor da classe Retangulo.
     * @param p1 Ponto do primeiro canto.
     * @param p2 Ponto do canto oposto.
     */
    public Retangulo(Ponto p1, Ponto p2) {
        this.p1 = p1;
        this.p2 = p2;
    }
    
    public Ponto getP1() {
        return p1;
    }

    public void setP1(Ponto p1) {
        this.p1 = p1;
    }

    public Ponto getP2() {
        return p2;
    }

    public void setP2(Ponto p2) {
        this.p2 = p2;
    }

    @Override
    public String toString() {
        return "Retangulo [p1=" + p1 + ", p2=" + p2 + "]";
    }
}