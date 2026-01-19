/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO;

/**
 *
 * @author Paulo Henrique
 */
public class Produto {

    private String codigo;
    private String nome;
    private double precoVenda;
    private int quantidadeEstoque;

    public Produto(String codigo, String nome, double precoVenda, int quantidadeEstoque) {
        this.codigo = codigo;
        this.nome = nome;
        this.precoVenda = precoVenda;
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public boolean baixarEstoque(int quantidade) {
        if (quantidade <= quantidadeEstoque) {
            quantidadeEstoque -= quantidade;
            return true;
        }
        return false;
    }

    public void adicionarEstoque(int quantidade) {
        quantidadeEstoque += quantidade;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setPrecoVenda(double precoVenda) {
    this.precoVenda = precoVenda;
}

    public double getPrecoVenda() {
        return precoVenda;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    @Override
    public String toString() {
        return codigo + " - " + nome +
               " | R$ " + precoVenda +
               " | Estoque: " + quantidadeEstoque;
    }
}