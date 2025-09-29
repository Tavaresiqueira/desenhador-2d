package reta;

import ponto.Ponto;

/**
 * Implementa um triângulo matemático.
 * 
 * @author Carolina Olmos, Deborah Saad, Joao Pedro Siqueira
 * @version 20250826
 */
public class Triangulo {
    private Ponto p1, p2, p3;

    /**
     * Construtor da classe Triangulo.
     * @param p1 Primeiro vértice.
     * @param p2 Segundo vértice.
     * @param p3 Terceiro vértice.
     */
    public Triangulo(Ponto p1, Ponto p2, Ponto p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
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

    public Ponto getP3() {
        return p3;
    }

    public void setP3(Ponto p3) {
        this.p3 = p3;
    }

    @Override
    public String toString() {
        return "Triangulo [p1=" + p1 + ", p2=" + p2 + ", p3=" + p3 + "]";
    }
}