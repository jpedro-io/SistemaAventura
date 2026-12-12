# Sistema de Árvore de Aventura - Grupo C

Aplicação JavaFX desktop para organização hierárquica de elementos de um jogo de aventura (mundo, fase, área, sala, desafio). Implementa 10 operações sobre uma árvore de dados com interface gráfica profissional. Projeto desenvolvido para avaliação da nota de trabalho da disciplina de Estruturas de Dados do curso de Sistemas de Informação do Instituto Federal da Bahia - Campus Vitória da Conquista.

## Tecnologias

- Java 17 / JavaFX 21.0.7
- Maven (com Maven Wrapper incluído)
- JavaFX para interface gráfica
- Maven Shade Plugin para JAR executável (uber JAR)

## Estrutura do projeto

```
Projeto claudio/
├── mvnw, mvnw.cmd, .mvn/          # Maven Wrapper
├── pom.xml                        # Configuração Maven + JavaFX + shade
├── SistemaAventura.jar            # JAR executável (uber JAR com JavaFX embutido)
├── SistemaAventura.bat            # Script de lançamento (duplo clique)
├── runtime/                       # JRE 21 com JavaFX embutido (jlink)
├── src/
│   └── main/java/com/projeto/aventura/
│       ├── Launcher.java          # Ponto de entrada (não estende Application)
│       ├── AplicativoAventura.java # Interface JavaFX (estende Application)
│       ├── AventuraTree.java      # Lógica da árvore (10 operações)
│       └── TreeNode.java          # Nó da árvore
└── style.css                      # Estilos da interface (tema grafite/preto)
```

## Operações implementadas

1. Criar elemento
2. Adicionar como filho
3. Alterar elemento
4. Remover elemento (com descendentes)
5. Buscar elemento
6. Obter caminho até elemento
7. Listar elementos sem filhos (folhas)
8. Contar salas
9. Elemento mais profundo
10. Exibir árvore completa

## Como executar

Dê duplo clique em `SistemaAventura.bat` ou execute:

```bash
java -jar SistemaAventura.jar
```

O JAR já contém todas as dependências JavaFX embutidas.

## Estilo da interface

- Fundo grafite/preto (#1a1a1a) — painéis (#242424) e campos (#28323E)
- Textos claros (#e0e0e0, #cccccc)
- Botões brancos (#FFFFFF) com texto preto e borda vermelha fina (#DC2626)
- Bordas discretas em cinza (#3a3a3a) em campos, títulos e área de resultado
- Layout 50/50 com SplitPane entre operações (esquerda) e resultado (direita)

## Autor

Grupo C - IFBA

Trabalho desenvolvido para disciplina de Estruturas de Dados.
