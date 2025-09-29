import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JLabel;
import javax.swing.JPanel;

import ponto.FiguraPontos;
import ponto.Ponto;
import ponto.PontoGr;
import reta.FiguraRetas;
import reta.RetanguloGr;
import reta.RetaGr;
import reta.TrianguloGr;
import circulo.CirculoGr;
import circulo.FiguraCirculos;

/**
 * Cria desenhos de acordo com o tipo e eventos do mouse
 * 
 * @author Carolina Olmos, Deborah Saad, Joao Pedro Siqueira
 * @version 20250826
 */
public class PainelDesenho extends JPanel implements MouseListener, MouseMotionListener {

    private JLabel msg;
    private TipoPrimitivo tipo;
    private Color corAtual;
    private int esp;

    // Pontos para controle do mouse
    private Ponto p1, p2;

    // Estrutura para armazenar as formas desenhadas
    private List<Object> formas = new ArrayList<>();
    
    // Forma temporária para o desenho "elástico"
    private Object formaAtual = null;

    public PainelDesenho(JLabel msg, TipoPrimitivo tipo, Color corAtual, int esp) {
        setTipo(tipo);
        setMsg(msg);
        setCorAtual(corAtual);
        setEsp(esp);
        this.addMouseListener(this);
        this.addMouseMotionListener(this);
        setBackground(Color.WHITE);
    }
    
    public void limpar() {
        formas.clear();
        formaAtual = null;
        repaint();
    }

    public List<Object> getFormas() {
        return this.formas;
    }

    public void setFormas(List<Object> formas) {
        this.formas = formas;
        formaAtual = null; // Ensure no elastic drawing is active
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Redesenha todas as formas armazenadas
        for (Object forma : formas) {
            desenharForma(g, forma);
        }
        
        // Desenha a forma "elástica" atual, se existir
        if (formaAtual != null) {
            desenharForma(g, formaAtual);
        }
    }
    
    private void desenharForma(Graphics g, Object forma) {
        if (forma instanceof PontoGr) {
            ((PontoGr) forma).desenharPonto(g);
        } else if (forma instanceof RetaGr) {
            ((RetaGr) forma).desenharReta(g);
        } else if (forma instanceof CirculoGr) {
            ((CirculoGr) forma).desenharCirculo(g);
        } else if (forma instanceof RetanguloGr) {
            ((RetanguloGr) forma).desenhar(g);
        } else if (forma instanceof TrianguloGr) {
            ((TrianguloGr) forma).desenhar(g);
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // Ponto inicial para todas as formas de arrastar
        p1 = new Ponto(e.getX(), e.getY());
        
        // O Ponto é a única forma que é desenhada no "pressionar"
        if (tipo == TipoPrimitivo.PONTO) {
            PontoGr ponto = new PontoGr(e.getX(), e.getY(), getCorAtual(), "", getEsp());
            formas.add(ponto);
            repaint();
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        // Ponto final (temporário) enquanto arrasta
        p2 = new Ponto(e.getX(), e.getY());
        
        switch (tipo) {
            case RETA:
                formaAtual = new RetaGr((int)p1.getX(), (int)p1.getY(), (int)p2.getX(), (int)p2.getY(), corAtual, esp);
                break;
            case CIRCULO:
                double raio = p1.calcularDistancia(p2);
                formaAtual = new CirculoGr(p1.getX(), p1.getY(), raio, corAtual, "", esp);
                break;
            case RETANGULO:
                formaAtual = new RetanguloGr(p1, p2, corAtual, esp);
                break;
            case TRIANGULO:
                // Cria um terceiro ponto para formar um triângulo retângulo
                Ponto p3 = new Ponto(p1.getX(), p2.getY());
                formaAtual = new TrianguloGr(p1, p2, p3, corAtual, esp);
                break;
            default:
                // Não faz nada para PONTO ou NENHUM
                break;
        }
        // Redesenha o painel para mostrar a pré-visualização elástica
        repaint();
    }
    
    @Override
    public void mouseReleased(MouseEvent e) {
        // Se havia uma forma elástica sendo desenhada, adiciona-a permanentemente
        if (formaAtual != null) {
            formas.add(formaAtual);
            formaAtual = null; // Limpa a forma temporária
        }
        // Redesenha para garantir que a forma final seja exibida corretamente
        repaint();
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        this.msg.setText("(" + e.getX() + ", " + e.getY() + ") - " + getTipo());
    }

    // Getters e Setters
    public void setTipo(TipoPrimitivo tipo) { this.tipo = tipo; }
    public TipoPrimitivo getTipo() { return this.tipo; }
    public void setEsp(int esp) { this.esp = esp; }
    public int getEsp() { return this.esp; }
    public void setCorAtual(Color corAtual) { this.corAtual = corAtual; }
    public Color getCorAtual() { return this.corAtual; }
    public void setMsg(JLabel msg) { this.msg = msg; }
    public JLabel getMsg() { return this.msg; }

    // Métodos não utilizados da interface
    public void mouseClicked(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}
}