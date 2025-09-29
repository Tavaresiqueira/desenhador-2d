package persistence;
import java.util.List;

// DTO for the main "figura" object containing lists of shapes
public class FiguraDTO {
    List<PontoDTO> ponto;
    List<RetaDTO> reta;
    List<CirculoDTO> circulo;
    List<RetanguloDTO> retangulo;
    List<TrianguloDTO> triangulo;
}