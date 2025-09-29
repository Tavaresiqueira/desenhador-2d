package persistence;

import java.awt.Color;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import circulo.CirculoGr;
import ponto.Ponto;
import ponto.PontoGr;
import reta.RetanguloGr;
import reta.RetaGr;
import reta.TrianguloGr;

public class JsonUtil {

    public static void saveFigure(List<Object> formas, int width, int height, String filePath) throws IOException {
        FiguraContainerDTO container = new FiguraContainerDTO();
        FiguraDTO figura = new FiguraDTO();
        
        figura.ponto = new ArrayList<>();
        figura.reta = new ArrayList<>();
        figura.circulo = new ArrayList<>();
        figura.retangulo = new ArrayList<>();
        figura.triangulo = new ArrayList<>();

        int pontoCount = 0, retaCount = 0, circuloCount = 0, retanguloCount = 0, trianguloCount = 0;

        for (Object forma : formas) {
            if (forma instanceof PontoGr) {
                PontoGr p = (PontoGr) forma;
                PontoDTO dto = new PontoDTO();
                dto.id = "ponto_" + (++pontoCount);
                dto.x = (double)p.getX() / width;
                dto.y = (double)p.getY() / height;
                dto.esp = p.getDiametro();
                dto.cor = toCorDTO(p.getCorPto());
                figura.ponto.add(dto);
            } else if (forma instanceof RetaGr) {
                RetaGr r = (RetaGr) forma;
                RetaDTO dto = new RetaDTO();
                dto.id = "reta_" + (++retaCount);
                dto.p1 = toPontoSimplesDTO(r.getP1(), width, height);
                dto.p2 = toPontoSimplesDTO(r.getP2(), width, height);
                dto.esp = r.getEspReta();
                dto.cor = toCorDTO(r.getCorReta());
                figura.reta.add(dto);
            } else if (forma instanceof CirculoGr) {
                CirculoGr c = (CirculoGr) forma;
                CirculoDTO dto = new CirculoDTO();
                dto.id = "circulo_" + (++circuloCount);
                dto.centro = toPontoSimplesDTO(c.getCentro(), width, height);
                dto.raio = c.getRaio() / Math.min(width, height); // Normalize radius
                dto.esp = c.getEspCirculo();
                dto.cor = toCorDTO(c.getCorCirculo());
                figura.circulo.add(dto);
            } else if (forma instanceof RetanguloGr) {
                RetanguloGr r = (RetanguloGr) forma;
                RetanguloDTO dto = new RetanguloDTO();
                dto.id = "retangulo_" + (++retanguloCount);
                dto.p1 = toPontoSimplesDTO(r.getP1(), width, height);
                dto.p2 = toPontoSimplesDTO(r.getP2(), width, height);
                dto.esp = r.getEspessura();
                dto.cor = toCorDTO(r.getCor());
                figura.retangulo.add(dto);
            } else if (forma instanceof TrianguloGr) {
                TrianguloGr t = (TrianguloGr) forma;
                TrianguloDTO dto = new TrianguloDTO();
                dto.id = "triangulo_" + (++trianguloCount);
                dto.p1 = toPontoSimplesDTO(t.getP1(), width, height);
                dto.p2 = toPontoSimplesDTO(t.getP2(), width, height);
                dto.p3 = toPontoSimplesDTO(t.getP3(), width, height);
                dto.esp = t.getEspessura();
                dto.cor = toCorDTO(t.getCor());
                figura.triangulo.add(dto);
            }
        }

        container.figura = figura;
        
        Gson gson = new GsonBuilder().setPrettyPrinting().create();
        try (FileWriter writer = new FileWriter(filePath)) {
            gson.toJson(container, writer);
        }
    }

    public static List<Object> loadFigure(String filePath, int width, int height) throws IOException {
        Gson gson = new Gson();
        List<Object> formas = new ArrayList<>();
        
        try (FileReader reader = new FileReader(filePath)) {
            FiguraContainerDTO container = gson.fromJson(reader, FiguraContainerDTO.class);
            if (container == null || container.figura == null) return formas; // Handle empty or invalid file
            
            FiguraDTO figura = container.figura;

            if (figura.ponto != null) {
                for (PontoDTO dto : figura.ponto) {
                    formas.add(new PontoGr((int)(dto.x * width), (int)(dto.y * height), toColor(dto.cor), "", dto.esp));
                }
            }
            if (figura.reta != null) {
                for (RetaDTO dto : figura.reta) {
                    Ponto p1 = toPonto(dto.p1, width, height);
                    Ponto p2 = toPonto(dto.p2, width, height);
                    formas.add(new RetaGr((int)p1.getX(), (int)p1.getY(), (int)p2.getX(), (int)p2.getY(), toColor(dto.cor), "", dto.esp));
                }
            }
            if (figura.circulo != null) {
                for (CirculoDTO dto : figura.circulo) {
                    Ponto centro = toPonto(dto.centro, width, height);
                    double raio = dto.raio * Math.min(width, height);
                    formas.add(new CirculoGr(centro.getX(), centro.getY(), raio, toColor(dto.cor), "", dto.esp));
                }
            }
            if (figura.retangulo != null) {
                for (RetanguloDTO dto : figura.retangulo) {
                    formas.add(new RetanguloGr(toPonto(dto.p1, width, height), toPonto(dto.p2, width, height), toColor(dto.cor), dto.esp));
                }
            }
            if (figura.triangulo != null) {
                for (TrianguloDTO dto : figura.triangulo) {
                    formas.add(new TrianguloGr(toPonto(dto.p1, width, height), toPonto(dto.p2, width, height), toPonto(dto.p3, width, height), toColor(dto.cor), dto.esp));
                }
            }
        }
        return formas;
    }

    // Helper methods for conversion
    private static CorDTO toCorDTO(Color color) {
        CorDTO dto = new CorDTO();
        dto.r = color.getRed();
        dto.g = color.getGreen();
        dto.b = color.getBlue();
        return dto;
    }
    
    private static Color toColor(CorDTO dto) {
        return new Color(dto.r, dto.g, dto.b);
    }

    private static PontoSimplesDTO toPontoSimplesDTO(Ponto p, int width, int height) {
        PontoSimplesDTO dto = new PontoSimplesDTO();
        dto.x = (double)p.getX() / width;
        dto.y = (double)p.getY() / height;
        return dto;
    }
    
    private static Ponto toPonto(PontoSimplesDTO dto, int width, int height) {
        return new Ponto(dto.x * width, dto.y * height);
    }
}