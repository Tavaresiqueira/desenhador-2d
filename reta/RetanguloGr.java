package reta;

import java.awt.Color;
import java.awt.Graphics;
import ponto.Ponto;

/**
 * Implementa um retângulo gráfico.
 * 
 * @author Carolina Olmos, Deborah Saad, Joao Pedro Siqueira
 * @version 20250826
 */
public class RetanguloGr extends Retangulo {
    private Color cor = Color.BLACK;
    private int espessura = 1;

    public RetanguloGr(Ponto p1, Ponto p2, Color cor, int espessura) {
        super(p1, p2);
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
     * Desenha o retângulo usando 4 retas.
     * @param g Objeto Graphics para desenhar.
     */
    public void desenhar(Graphics g) {
        int x1 = (int) getP1().getX();
        int y1 = (int) getP1().getY();
        int x2 = (int) getP2().getX();
        int y2 = (int) getP2().getY();

        // Desenha as 4 retas que formam o retângulo
        FiguraRetas.desenharReta(g, x1, y1, x2, y1, "", espessura, cor);
        FiguraRetas.desenharReta(g, x2, y1, x2, y2, "", espessura, cor);
        FiguraRetas.desenharReta(g, x2, y2, x1, y2, "", espessura, cor);
        FiguraRetas.desenharReta(g, x1, y2, x1, y1, "", espessura, cor);
    }
}