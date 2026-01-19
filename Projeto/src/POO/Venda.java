/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO;

/**
 *
 * @author Paulo Henrique
 */
import java.time.LocalDateTime;

public class Venda {

    private Produto produto;
    private int quantidade;
    private double valorTotal;
    private LocalDateTime dataHora;
    private String nomeCliente;

    public Venda(Produto produto, int quantidade, String nomeCliente) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.nomeCliente = nomeCliente;
        this.valorTotal = produto.getPrecoVenda() * quantidade;
        this.dataHora = LocalDateTime.now();
    }

    public double getValorTotal() {
        return valorTotal;
    }

    @Override
    public String toString() {
        return dataHora +
               " | Cliente: " + nomeCliente +
               " | Produto: " + produto.getCodigo() +
               " | Qtde: " + quantidade +
               " | Total: R$ " + valorTotal;
    }
}
