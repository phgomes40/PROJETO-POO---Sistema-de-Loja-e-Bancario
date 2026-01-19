/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO;

/**
 *
 * @author Paulo Henrique
 */
import java.util.HashMap;
import java.util.Map;

public class Compra {

    private String notaFiscal;
    private Map<Produto, Integer> itens;
    private double valorTotal;

    public Compra(String notaFiscal) {
        this.notaFiscal = notaFiscal;
        this.itens = new HashMap<>();
        this.valorTotal = 0.0;
    }

    public void adicionarProduto(Produto produto, int quantidade, double precoCompra) {
        //adiciona produto à compra
        itens.put(produto, quantidade);

        //define preço de venda com 30% de lucro
        double precoVenda = precoCompra * 1.3;
        produto.setPrecoVenda(precoVenda);

        //adiciona ao estoque
        produto.adicionarEstoque(quantidade);

        //atualiza valor total da compra
        valorTotal += precoCompra * quantidade;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public Map<Produto, Integer> getItens() {
        return itens;
    }

    public String getNotaFiscal() {
        return notaFiscal;
    }
}
