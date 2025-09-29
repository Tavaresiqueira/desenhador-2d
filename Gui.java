import java.awt.BorderLayout;
import java.awt.Color;
import java.io.File;
import java.io.IOException;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JSlider;
import javax.swing.JToolBar;
import javax.swing.filechooser.FileNameExtensionFilter;

import persistence.JsonUtil;

@SuppressWarnings("serial")
/**
 * Cria a interface com o usuario (GUI)
 * 
 * @author Carolina Olmos, Deborah Saad, Joao Pedro Siqueira
 * @version 20250826
 */
class Gui extends JFrame {
    // Tipo Atual de primitivo
    private TipoPrimitivo tipoAtual = TipoPrimitivo.NENHUM;

    // Cor atual
    private Color corAtual = Color.BLACK;

    // Espessura atual do primitivo
    private int espAtual = 1;

    // Componentes de GUI
    private JToolBar barraComandos = new JToolBar();
    private JLabel msg = new JLabel("Msg: ");
    private PainelDesenho areaDesenho = new PainelDesenho(msg, tipoAtual, corAtual, 10);

    // Botoes
    private JButton jbPonto = new JButton("Ponto");
    private JButton jbReta = new JButton("Reta");
    private JButton jbCirculo = new JButton("Circulo");
    private JButton jbRetangulo = new JButton("Retangulo");
    private JButton jbTriangulo = new JButton("Triangulo");
    private JButton jbLimpar = new JButton("Limpar");
    private JButton jbCor = new JButton("Cor");
    
    // --- NEW BUTTONS FOR PERSISTENCE ---
    private JButton jbSalvar = new JButton("Salvar");
    private JButton jbAbrir = new JButton("Abrir");

    private JButton jbSair = new JButton("Sair");

    private JLabel jlEsp = new JLabel("   Espessura: " + String.format("%-5s", 1));
    private JSlider jsEsp = new JSlider(1, 50, 1);

    /**
     * Constroi a GUI
     *
     * @param larg largura da janela
     * @param alt altura da janela
     */
    public Gui(int larg, int alt) {
        super("Testa Primitivos");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(larg, alt);
        setVisible(true);
        setResizable(false);

        // Adicionando os componentes
        barraComandos.add(jbPonto);
        barraComandos.add(jbReta);
        barraComandos.add(jbCirculo);
        barraComandos.add(jbRetangulo);
        barraComandos.add(jbTriangulo);
        barraComandos.add(jbLimpar);
        barraComandos.add(jbCor);
        barraComandos.add(jlEsp);
        barraComandos.add(jsEsp);
        areaDesenho.setEsp(espAtual);

        // --- ADDED SAVE AND OPEN BUTTONS TO TOOLBAR ---
        barraComandos.add(jbSalvar);
        barraComandos.add(jbAbrir);

        barraComandos.add(jbSair);

        add(barraComandos, BorderLayout.NORTH);                
        add(areaDesenho, BorderLayout.CENTER);                
        add(msg, BorderLayout.SOUTH);

        // Adiciona "tratador" de eventos
        jbPonto.addActionListener(e -> {
            tipoAtual = TipoPrimitivo.PONTO;
            areaDesenho.setTipo(tipoAtual);
        });        
        jbReta.addActionListener(e -> {
            tipoAtual = TipoPrimitivo.RETA;
            areaDesenho.setTipo(tipoAtual);
        });        
        jbCirculo.addActionListener(e -> {
            tipoAtual = TipoPrimitivo.CIRCULO;
            areaDesenho.setTipo(tipoAtual);
        });
        jbRetangulo.addActionListener(e -> {
            tipoAtual = TipoPrimitivo.RETANGULO;
            areaDesenho.setTipo(tipoAtual);
        });
        jbTriangulo.addActionListener(e -> {
            tipoAtual = TipoPrimitivo.TRIANGULO;
            areaDesenho.setTipo(tipoAtual);
        });
        jbLimpar.addActionListener(e -> {
            areaDesenho.limpar();
            jsEsp.setValue(1);
            areaDesenho.setTipo(TipoPrimitivo.NENHUM);
            repaint();
        });        
        jbCor.addActionListener(e -> {
            Color c = JColorChooser.showDialog(null, "Escolha uma cor", msg.getForeground()); 
            if (c != null){ 
                corAtual = c;
            }
            areaDesenho.setCorAtual(corAtual);
        });  
        jsEsp.addChangeListener(e -> {
            espAtual = jsEsp.getValue();
            jlEsp.setText("   Espessura: " + String.format("%-5s", espAtual));
            areaDesenho.setEsp(espAtual);        
        });        
        
        // --- NEW ACTION LISTENERS FOR SAVE AND OPEN ---
        jbSalvar.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Salvar Desenho");
            fileChooser.setFileFilter(new FileNameExtensionFilter("JSON Files", "json"));
            int userSelection = fileChooser.showSaveDialog(this);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToSave = fileChooser.getSelectedFile();
                String filePath = fileToSave.getAbsolutePath();
                // Ensure the file has a .json extension
                if (!filePath.toLowerCase().endsWith(".json")) {
                    filePath += ".json";
                }
                try {
                    JsonUtil.saveFigure(areaDesenho.getFormas(), areaDesenho.getWidth(), areaDesenho.getHeight(), filePath);
                    JOptionPane.showMessageDialog(this, "Desenho salvo com sucesso!");
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(this, "Erro ao salvar o arquivo: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        jbAbrir.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Abrir Desenho");
            fileChooser.setFileFilter(new FileNameExtensionFilter("JSON Files", "json"));
            int userSelection = fileChooser.showOpenDialog(this);
            if (userSelection == JFileChooser.APPROVE_OPTION) {
                File fileToOpen = fileChooser.getSelectedFile();
                try {
                    // Get the list of shapes from the file and set it on the drawing panel
                    areaDesenho.setFormas(JsonUtil.loadFigure(fileToOpen.getAbsolutePath(), areaDesenho.getWidth(), areaDesenho.getHeight()));
                } catch (IOException ex) {
                     JOptionPane.showMessageDialog(this, "Erro ao abrir o arquivo: " + ex.getMessage(), "Erro", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        jbSair.addActionListener(e -> {
            System.exit(0);
        });        
    }
}