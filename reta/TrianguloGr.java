package reta;

import java.awt.Color;
import java.awt.Graphics;
import ponto.Ponto;

/**
 * Implementa um triângulo gráfico.
 * 
 * @author Carolina Olmos, Deborah Saad, Joao Pedro Siqueira
 * @version 20250826
 */
public class TrianguloGr extends Triangulo {
    private Color cor = Color.BLACK;
    private int espessura = 1;

    public TrianguloGr(Ponto p1, Ponto p2, Ponto p3, Color cor, int espessura) {
        super(p1, p2, p3);
        this.cor = cor;
        this.espessura = espessura;
    }

    public Color getCor() {
        return cor;
    }

    public void setCor(Color cor) {
        this.cor = cor;
    }

    public int getEspessura() {
        return espessura;
    }

    public void setEspessura(int espessura) {
        this.espessura = espessura;
    }

    /**
     * Desenha o triângulo usando 3 retas.
     * @param g Objeto Graphics para desenhar.
     */
    public void desenhar(Graphics g) {
        int x1 = (int) getP1().getX();
        int y1 = (int) getP1().getY();
        int x2 = (int) getP2().getX();
        int y2 = (int) getP2().getY();
        int x3 = (int) getP3().getX();
        int y3 = (int) getP3().getY();

        FiguraRetas.desenharReta(g, x1, y1, x2, y2, "", espessura, cor);
        FiguraRetas.desenharReta(g, x2, y2, x3, y3, "", espessura, cor);
        FiguraRetas.desenharReta(g, x3, y3, x1, y1, "", espessura, cor);
    }
}