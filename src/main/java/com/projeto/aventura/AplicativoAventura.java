package com.projeto.aventura;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class AplicativoAventura extends Application {

    private AventuraTree tree;
    private TextField txtNome;
    private ComboBox<String> cmbTipo;
    private TextArea txtDescricao;
    private TextField txtPaiNome;
    private TextArea txtResultado;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        tree = new AventuraTree();
        stage.setTitle("Sistema de Organizacao de Jogo de Aventura - Grupo C");
        stage.setMinWidth(1000);
        stage.setMinHeight(700);

        BorderPane root = new BorderPane();
        root.getStyleClass().add("root");
        root.setPadding(new Insets(15));

        VBox cabecalho = new VBox(10);
        cabecalho.getStyleClass().add("cabecalho");

        Label titulo = new Label("ARVORE DE AVENTURA");
        titulo.getStyleClass().add("titulo-principal");

        Label subtitulo = new Label("Sistema de Organizacao de Jogo de Aventura - Grupo C");
        subtitulo.getStyleClass().add("subtitulo");

        Separator sepTopo = new Separator();
        sepTopo.getStyleClass().add("separador-topo");

        cabecalho.getChildren().addAll(titulo, subtitulo, sepTopo);
        root.setTop(cabecalho);

        VBox esquerdo = criarPainelOperacoes();
        VBox direito = criarPainelResultado();

        SplitPane split = new SplitPane(esquerdo, direito);
        split.setDividerPosition(0, 0.5);
        root.setCenter(split);

        Scene scene = new Scene(root);
        scene.getStylesheets().add(getClass().getResource("/style.css").toExternalForm());
        stage.setScene(scene);
        stage.show();
    }

    private VBox criarPainelOperacoes() {
        VBox painel = new VBox(12);
        painel.getStyleClass().add("painel-lateral");

        Label lblNome = new Label("Nome do Elemento:");
        lblNome.getStyleClass().add("label-campo");

        txtNome = new TextField();
        txtNome.setPromptText("Digite o nome");
        txtNome.getStyleClass().add("campo-texto");

        Label lblTipo = new Label("Tipo:");
        lblTipo.getStyleClass().add("label-campo");

        cmbTipo = new ComboBox<>();
        cmbTipo.getItems().addAll("mundo", "fase", "area", "sala", "desafio");
        cmbTipo.setValue("area");
        cmbTipo.getStyleClass().add("combo-box");

        Label lblDescricao = new Label("Descricao:");
        lblDescricao.getStyleClass().add("label-campo");

        txtDescricao = new TextArea();
        txtDescricao.setPrefHeight(70);
        txtDescricao.setWrapText(true);
        txtDescricao.setPromptText("Descricao (opcional)");
        txtDescricao.getStyleClass().add("campo-area");

        Label lblPai = new Label("Elemento Pai (nome):");
        lblPai.getStyleClass().add("label-campo");

        txtPaiNome = new TextField();
        txtPaiNome.setPromptText("Nome do pai (vazio = raiz)");
        txtPaiNome.getStyleClass().add("campo-texto");

        Separator sep = new Separator();
        sep.getStyleClass().add("separador-interno");

        GridPane gridBotoes = new GridPane();
        gridBotoes.getStyleClass().add("grid-botoes");

        Button btn1 = new Button("1. Criar Elemento");
        Button btn2 = new Button("2. Adicionar como Filho");
        Button btn3 = new Button("3. Alterar Elemento");
        Button btn4 = new Button("4. Remover Elemento");
        Button btn5 = new Button("5. Buscar Elemento");
        Button btn6 = new Button("6. Caminho p/ Elemento");
        Button btn7 = new Button("7. Listar Sem Filhos");
        Button btn8 = new Button("8. Contar Salas");
        Button btn9 = new Button("9. Mais Profundo");
        Button btn10 = new Button("10. Exibir Arvore");

        Button[] botoes = {btn1, btn2, btn3, btn4, btn5, btn6, btn7, btn8, btn9, btn10};
        for (Button btn : botoes) {
            btn.getStyleClass().add("botao-operacao");
            btn.setMaxWidth(Double.MAX_VALUE);
            btn.setPrefHeight(38);
        }

        btn1.setOnAction(e -> handleCriar());
        btn2.setOnAction(e -> handleAdicionarFilho());
        btn3.setOnAction(e -> handleAlterar());
        btn4.setOnAction(e -> handleRemover());
        btn5.setOnAction(e -> handleBuscar());
        btn6.setOnAction(e -> handleCaminho());
        btn7.setOnAction(e -> handleSemFilhos());
        btn8.setOnAction(e -> handleContarSalas());
        btn9.setOnAction(e -> handleMaisProfundo());
        btn10.setOnAction(e -> handleExibirArvore());

        gridBotoes.add(btn1, 0, 0);
        gridBotoes.add(btn2, 1, 0);
        gridBotoes.add(btn3, 0, 1);
        gridBotoes.add(btn4, 1, 1);
        gridBotoes.add(btn5, 0, 2);
        gridBotoes.add(btn6, 1, 2);
        gridBotoes.add(btn7, 0, 3);
        gridBotoes.add(btn8, 1, 3);
        gridBotoes.add(btn9, 0, 4);
        gridBotoes.add(btn10, 1, 4);

        painel.getChildren().addAll(lblNome, txtNome, lblTipo, cmbTipo, lblDescricao, txtDescricao, lblPai, txtPaiNome, sep, gridBotoes);
        return painel;
    }

    private VBox criarPainelResultado() {
        VBox painel = new VBox(10);
        painel.getStyleClass().add("painel-resultado");

        Label lbl = new Label("Resultado / Saida:");
        lbl.getStyleClass().add("label-resultado");

        Separator sep = new Separator();
        sep.getStyleClass().add("separador-interno");

        txtResultado = new TextArea();
        txtResultado.setEditable(false);
        txtResultado.setWrapText(true);
        txtResultado.getStyleClass().add("area-resultado");

        painel.getChildren().addAll(lbl, sep, txtResultado);
        return painel;
    }

    private void appendResultado(String texto) {
        txtResultado.appendText(texto + "\n");
    }

    private void limparResultado() {
        txtResultado.clear();
    }

    private void handleCriar() {
        String nome = txtNome.getText().trim();
        if (nome.isEmpty()) { showErro("Erro", "Informe o nome do elemento."); return; }
        String tipo = cmbTipo.getValue();
        String descricao = txtDescricao.getText().trim();
        String paiNome = txtPaiNome.getText().trim();

        if (tree.isVazio()) {
            tree.criarElemento(nome, tipo, descricao);
            appendResultado("Raiz criada: " + nome + " (" + tipo + ")");
        } else if (!paiNome.isEmpty()) {
            var paiOp = tree.buscarElemento(paiNome);
            if (paiOp.isPresent()) {
                TreeNode novo = tree.criarElemento(nome, tipo, descricao);
                tree.adicionarFilho(paiNome, novo);
                appendResultado("Criado '" + nome + "' como filho de '" + paiNome + "'");
            } else {
                showErro("Erro", "Pai '" + paiNome + "' nao encontrado.");
            }
        } else {
            showErro("Erro", "Informe o nome do elemento pai.");
        }
    }

    private void handleAdicionarFilho() {
        String nome = txtNome.getText().trim();
        if (nome.isEmpty()) { showErro("Erro", "Informe o nome do elemento."); return; }
        String tipo = cmbTipo.getValue();
        String descricao = txtDescricao.getText().trim();
        String paiNome = txtPaiNome.getText().trim();

        if (tree.isVazio()) {
            tree.criarElemento(nome, tipo, descricao);
            appendResultado("Raiz criada: " + nome);
        } else if (!paiNome.isEmpty()) {
            var paiOp = tree.buscarElemento(paiNome);
            if (paiOp.isPresent()) {
                TreeNode novo = tree.criarElemento(nome, tipo, descricao);
                tree.adicionarFilho(paiNome, novo);
                appendResultado("'" + nome + "' adicionado como filho de '" + paiNome + "'");
            } else {
                showErro("Erro", "Pai '" + paiNome + "' nao encontrado.");
            }
        } else {
            showErro("Erro", "Informe o nome do pai.");
        }
    }

    private void handleAlterar() {
        String nomeAntigo = txtNome.getText().trim();
        if (nomeAntigo.isEmpty()) { showErro("Erro", "Informe o nome do elemento a alterar."); return; }
        String novoNome = txtPaiNome.getText().trim();
        String novoTipo = cmbTipo.getValue();
        String novaDesc = txtDescricao.getText().trim();

        if (tree.alterarElemento(nomeAntigo, novoNome.isEmpty() ? null : novoNome, novoTipo, novaDesc.isEmpty() ? null : novaDesc)) {
            String novoNomeFinal = novoNome.isEmpty() ? nomeAntigo : novoNome;
            appendResultado("Elemento '" + nomeAntigo + "' alterado para '" + novoNomeFinal + "'");
        } else {
            showErro("Erro", "Elemento '" + nomeAntigo + "' nao encontrado.");
        }
    }

    private void handleRemover() {
        String nome = txtNome.getText().trim();
        if (nome.isEmpty()) { showErro("Erro", "Informe o nome do elemento a remover."); return; }
        if (tree.removerElemento(nome)) {
            appendResultado("'" + nome + "' e descendentes removidos.");
        } else {
            showErro("Erro", "Elemento '" + nome + "' nao encontrado.");
        }
    }

    private void handleBuscar() {
        String nome = txtNome.getText().trim();
        if (nome.isEmpty()) { showErro("Erro", "Informe o nome a buscar."); return; }
        var op = tree.buscarElemento(nome);
        if (op.isPresent()) {
            TreeNode n = op.get();
            limparResultado();
            appendResultado("ELEMENTO ENCONTRADO");
            appendResultado("Nome: " + n.getNome());
            appendResultado("Tipo: " + n.getTipo());
            appendResultado("Descricao: " + n.getDescricao());
            appendResultado("Profundidade: " + n.getProfundidade());
            appendResultado("Pai: " + (n.getPai() != null ? n.getPai().getNome() : "raiz"));
        } else {
            showErro("Busca", "Elemento '" + nome + "' nao encontrado.");
        }
    }

    private void handleCaminho() {
        String nome = txtNome.getText().trim();
        if (nome.isEmpty()) { showErro("Erro", "Informe o nome do elemento."); return; }
        var caminho = tree.obterCaminho(nome);
        if (caminho == null || caminho.isEmpty()) {
            showErro("Caminho", "Elemento '" + nome + "' nao encontrado.");
            return;
        }
        limparResultado();
        appendResultado("CAMINHO ATE '" + nome + "'");
        for (int i = 0; i < caminho.size(); i++) {
            TreeNode n = caminho.get(i);
            appendResultado((i > 0 ? "  -> " : "") + n.getNome() + " (" + n.getTipo() + ")");
        }
    }

    private void handleSemFilhos() {
        var lista = tree.listarSemFilhos();
        limparResultado();
        appendResultado("ELEMENTOS SEM FILHOS (" + lista.size() + ")");
        for (TreeNode n : lista) {
            appendResultado("- " + n.getNome() + " (" + n.getTipo() + ")");
        }
    }

    private void handleContarSalas() {
        String mundoNome = txtPaiNome.getText().trim();
        if (!mundoNome.isEmpty()) {
            var op = tree.buscarElemento(mundoNome);
            if (op.isPresent()) {
                appendResultado("Salas em '" + mundoNome + "': " + tree.contarSalas(op.get()));
            } else {
                showErro("Erro", "Mundo '" + mundoNome + "' nao encontrado.");
            }
        } else {
            appendResultado("Total de salas na arvore: " + tree.contarSalas(null));
        }
    }

    private void handleMaisProfundo() {
        TreeNode n = tree.getElementoMaisProfundo();
        if (n == null) { appendResultado("Arvore vazia."); return; }
        limparResultado();
        appendResultado("ELEMENTO MAIS PROFUNDO");
        appendResultado("Nome: " + n.getNome());
        appendResultado("Tipo: " + n.getTipo());
        appendResultado("Descricao: " + n.getDescricao());
        appendResultado("Profundidade: " + n.getProfundidade());

        var caminho = tree.obterCaminho(n.getNome());
        if (caminho != null) {
            appendResultado("Caminho:");
            for (int i = 0; i < caminho.size(); i++) {
                appendResultado((i > 0 ? "  -> " : "") + caminho.get(i).getNome());
            }
        }
    }

    private void handleExibirArvore() {
        limparResultado();
        appendResultado("MAPA HIERARQUICO");
        appendResultado(tree.exibirArvore());
    }

    private void showErro(String titulo, String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.getDialogPane().getStyleClass().add("dialog-pane");
        alert.showAndWait();
    }
}