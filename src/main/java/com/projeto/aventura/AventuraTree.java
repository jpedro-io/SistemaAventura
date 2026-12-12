package com.projeto.aventura;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AventuraTree {
    private TreeNode raiz;

    public AventuraTree() { this.raiz = null; }

    public TreeNode getRaiz() { return raiz; }
    public void setRaiz(TreeNode raiz) { this.raiz = raiz; }
    public boolean isVazio() { return raiz == null; }

    public TreeNode criarElemento(String nome, String tipo, String descricao) {
        TreeNode novo = new TreeNode(nome, tipo, descricao);
        if (raiz == null) raiz = novo;
        return novo;
    }

    public boolean adicionarFilho(String nomePai, TreeNode filho) {
        if (raiz == null) return false;
        Optional<TreeNode> paiOp = buscarPorNomeRaiz(nomePai);
        if (paiOp.isPresent()) {
            paiOp.get().addFilho(filho);
            return true;
        }
        return false;
    }

    private Optional<TreeNode> buscarPorNomeRaiz(String nome) {
        if (raiz == null) return Optional.empty();
        if (raiz.getNome().equalsIgnoreCase(nome)) return Optional.of(raiz);
        return raiz.buscarPorNome(nome);
    }

    public boolean alterarElemento(String nomeAntigo, String novoNome, String novoTipo, String novaDescricao) {
        Optional<TreeNode> op = buscarPorNomeRaiz(nomeAntigo);
        if (op.isPresent()) {
            TreeNode nodo = op.get();
            if (novoNome != null) nodo.setNome(novoNome);
            if (novoTipo != null) nodo.setTipo(novoTipo);
            if (novaDescricao != null) nodo.setDescricao(novaDescricao);
            return true;
        }
        return false;
    }

    public boolean removerElemento(String nome) {
        if (raiz == null) return false;
        if (raiz.getNome().equalsIgnoreCase(nome)) { raiz = null; return true; }
        return removerElementoRaiz(nome, raiz);
    }

    private boolean removerElementoRaiz(String nome, TreeNode pai) {
        for (int i = 0; i < pai.getFilhos().size(); i++) {
            TreeNode filho = pai.getFilhos().get(i);
            if (filho.getNome().equalsIgnoreCase(nome)) { pai.removeFilho(filho); return true; }
            if (removerElementoRaiz(nome, filho)) return true;
        }
        return false;
    }

    public Optional<TreeNode> buscarElemento(String nome) {
        if (raiz == null) return Optional.empty();
        if (raiz.getNome().equalsIgnoreCase(nome)) return Optional.of(raiz);
        return raiz.buscarPorNome(nome);
    }

    public List<TreeNode> obterCaminho(String nome) {
        Optional<TreeNode> alvo = buscarElemento(nome);
        if (!alvo.isPresent()) return null;
        List<TreeNode> caminho = new ArrayList<>();
        TreeNode atual = alvo.get();
        while (atual != null) {
            caminho.add(0, atual);
            atual = atual.getPai();
        }
        return caminho;
    }

    public List<TreeNode> listarSemFilhos() {
        if (raiz == null) return java.util.Collections.emptyList();
        return raiz.listarSemFilhos();
    }

    public int contarSalas(TreeNode mundo) {
        if (mundo == null) {
            if (raiz == null) return 0;
            return contarSalasRec(raiz);
        }
        return contarSalasRec(mundo);
    }

    private int contarSalasRec(TreeNode node) {
        int total = 0;
        if ("sala".equalsIgnoreCase(node.getTipo())) total++;
        for (TreeNode filho : node.getFilhos()) total += contarSalasRec(filho);
        return total;
    }

    public TreeNode getElementoMaisProfundo() {
        if (raiz == null) return null;
        return getElementoMaisProfundoRec(raiz, 0);
    }

    private TreeNode getElementoMaisProfundoRec(TreeNode node, int profundidadeAtual) {
        TreeNode maisProfundo = node;
        int maxProfundidade = profundidadeAtual;
        for (TreeNode filho : node.getFilhos()) {
            TreeNode profundo = getElementoMaisProfundoRec(filho, profundidadeAtual + 1);
            if (profundo != null && getProfundidadeRec(filho, profundidadeAtual + 1) > maxProfundidade) {
                maxProfundidade = getProfundidadeRec(filho, profundidadeAtual + 1);
                maisProfundo = profundo;
            }
        }
        return maisProfundo;
    }

    private int getProfundidadeRec(TreeNode node, int base) {
        int depth = base;
        TreeNode pai = node.getPai();
        while (pai != null) { depth++; pai = pai.getPai(); }
        return depth;
    }

    public String exibirArvore() {
        if (raiz == null) return "Árvore vazia";
        return exibirArvoreRec(raiz, 0);
    }

    private String exibirArvoreRec(TreeNode node, int indent) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("%s%s\n", "  ".repeat(indent), node));
        for (TreeNode filho : node.getFilhos()) sb.append(exibirArvoreRec(filho, indent + 1));
        return sb.toString();
    }
}