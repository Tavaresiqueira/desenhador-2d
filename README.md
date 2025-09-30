# Desenhador 2D 🎨

Este é um projeto de uma aplicação de desenho vetorial simples, similar ao Microsoft Paint, desenvolvida em Java com a biblioteca gráfica Swing. O programa permite ao usuário desenhar primitivas gráficas como pontos, retas, círculos, retângulos e triângulos em uma tela, com a capacidade de salvar e carregar os desenhos em formato JSON.

## ✨ Screenshot

*É altamente recomendável que você tire um screenshot do seu programa em execução e substitua o link abaixo.*

![Screenshot do Desenhador 2D](https://i.imgur.com/your-screenshot-url.png) 
*(Substitua este link por uma imagem do seu projeto!)*

---

## 🚀 Funcionalidades Principais

*   **Desenho de Primitivas Gráficas:**
    *   Ponto
    *   Reta
    *   Círculo
    *   Retângulo
    *   Triângulo
*   **Controle de Atributos:**
    *   **Seleção de Cor:** Um seletor de cores completo para escolher a cor do traço.
    *   **Controle de Espessura:** Um slider para ajustar a espessura do traço em tempo real.
*   **Gerenciamento da Tela:**
    *   **Limpar:** Um botão para apagar todo o desenho e recomeçar.
    *   **Coordenadas:** Exibição contínua das coordenadas do mouse na tela.
*   **Persistência de Desenhos:**
    *   **Salvar:** Salva a figura atual em um arquivo no formato `.json`.
    *   **Abrir:** Carrega uma figura a partir de um arquivo `.json` e a exibe na tela.

---

## 🛠️ Arquitetura do Projeto

O código é organizado em pacotes para separar as responsabilidades, seguindo princípios de orientação a objetos.

*   **`ponto`, `reta`, `circulo`:**
    *   Contêm as classes que representam as formas geométricas.
    *   Cada forma possui uma classe para o **modelo matemático** (ex: `Reta.java`) e outra para sua **representação gráfica** (ex: `RetaGr.java`), que herda da primeira e adiciona atributos visuais como cor e espessura.

*   **`persistence`:**
    *   Responsável por toda a lógica de serialização e desserialização dos desenhos.
    *   `JsonUtil.java` contém os métodos para converter a lista de objetos gráficos em um arquivo JSON e vice-versa, utilizando a biblioteca `org.json`.

*   **Raiz do Projeto:**
    *   `Gui.java`: Constrói a janela principal, a barra de ferramentas e gerencia os eventos dos botões.
    *   `PainelDesenho.java`: É a "tela" onde os desenhos são de fato renderizados. Gerencia os eventos do mouse (clicar, arrastar) para criar as formas.
    *   `App.java`: A classe principal que inicializa a aplicação.

---

## 💻 Tecnologias Utilizadas

*   **Java 8+**
*   **Java Swing** para a interface gráfica (GUI).
*   **org.json (JSON-Java)** para a manipulação de arquivos JSON.

---

## ▶️ Como Executar o Projeto

Para compilar e executar este projeto, siga os passos abaixo.

### Pré-requisitos

*   JDK 8 ou superior instalado.
*   Um IDE Java como BlueJ, Eclipse ou IntelliJ IDEA.

### Passos para Execução

1.  **Clone o repositório:**
    ```bash
    git clone https://github.com/Tavaresiqueira/desenhador-2d.git
    ```

2.  **Adicione a biblioteca `org.json`:**
    O projeto depende da biblioteca `org.json`. Você precisa adicioná-la ao seu ambiente.
    
    *   **Para BlueJ:**
        1.  Baixe o arquivo `.jar` [aqui](https://search.maven.org/artifact/org.json/json).
        2.  No BlueJ, vá em **Ferramentas (Tools) > Preferências (Preferences) > Bibliotecas (Libraries)**.
        3.  Clique em **"Adicionar Arquivo..."** e selecione o arquivo `.jar` que você baixou.
        4.  Reinicie o BlueJ.

    *   **Para Eclipse / IntelliJ IDEA:**
        1.  Baixe o arquivo `.jar` da mesma forma.
        2.  Clique com o botão direito no seu projeto no explorador de arquivos.
        3.  Vá em **Build Path > Configure Build Path... > Libraries**.
        4.  Clique em **"Add External JARs..."** e adicione o arquivo `.jar`.

3.  **Compile e Execute:**
    *   Abra o projeto no seu IDE.
    *   Compile todos os arquivos.
    *   Execute o método `main` da classe `App.java`.

---

### 📝 Formato de Persistência (JSON)

Todos os desenhos são salvos em um arquivo `.json` com uma estrutura clara e normalizada. As coordenadas e o raio são salvos como valores percentuais (entre 0 e 1) para permitir que o desenho seja redimensionado para diferentes tamanhos de janela no futuro.

**Exemplo de um arquivo `desenho.json`:**
```json
{
    "figura": {
        "ponto": [
            {
                "x": 0.162,
                "y": 0.693,
                "cor": {
                    "r": 0,
                    "g": 102,
                    "b": 102
                },
                "esp": 5,
                "id": "ponto_1"
            }
        ],
        "reta": [
            {
                "p1": {
                    "x": 0.669,
                    "y": 0.434
                },
                "p2": {
                    "x": 0.669,
                    "y": 0.484
                },
                "cor": {
                    "r": 79,
                    "g": 56,
                    "b": 7
                },
                "esp": 12,
                "id": "reta_1"
            }
        ],
        "triangulo": [
            {
                "p1": {
                    "x": 0.508,
                    "y": 0.488
                },
                "p2": {
                    "x": 0.834,
                    "y": 0.494
                },
                "p3": {
                    "x": 0.67,
                    "y": 0.711
                },
                "cor": {
                    "r": 255,
                    "g": 153,
                    "b": 153
                },
                "esp": 6,
                "id": "triangulo_1"
            }
        ]
    }
}
