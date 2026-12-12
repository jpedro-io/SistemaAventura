package com.projeto.aventura;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TreeNode {
    private String nome;
    private String tipo;
    private String descricao;
    private TreeNode pai;
    private List<TreeNode> filhos;

    public TreeNode(String nome, String tipo) {
        this(nome, tipo, "");
    }

    public TreeNode(String nome, String tipo, String descricao) {
        this.nome = nome;
        this.tipo = tipo;
        this.descricao = descricao;
        this.pai = null;
        this.filhos = new ArrayList<>();
    }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public TreeNode getPai() { return pai; }
    public void setPai(TreeNode pai) { this.pai = pai; }
    public List<TreeNode> getFilhos() { return filhos; }

    public void addFilho(TreeNode filho) {
        filho.setPai(this);
        filhos.add(filho);
    }

    public void removeFilho(TreeNode filho) {
        filhos.remove(filho);
        filho.setPai(null);
    }

    public int getProfundidade() {
        int depth = 0;
        TreeNode node = this;
        while (node.getPai() != null) { depth++; node = node.getPai(); }
        return depth;
    }

    public int getTotalDescendentes() {
        int total = 0;
        for (TreeNode filho : filhos) total += 1 + filho.getTotalDescendentes();
        return total;
    }

    public Optional<TreeNode> buscarPorNome(String nome) {
        if (this.nome.equalsIgnoreCase(nome)) return Optional.of(this);
        for (TreeNode filho : filhos) {
            Optional<TreeNode> encontrado = filho.buscarPorNome(nome);
            if (encontrado.isPresent()) return encontrado;
        }
        return Optional.empty();
    }

    public List<TreeNode> listarSemFilhos() {
        List<TreeNode> semFilhos = new ArrayList<>();
        if (filhos.isEmpty()) semFilhos.add(this);
        for (TreeNode filho : filhos) semFilhos.addAll(filho.listarSemFilhos());
        return semFilhos;
    }

    @Override
    public String toString() {
        return String.format("%s (%s)", nome, tipo);
    }
}