/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package POO;

/**
 *
 * @author Paulo Henrique
 */
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

public class Loja {

    private String nomeLoja;
    private String cnpj;
    private Endereco endereco;
    private String telefone;
    private String email;

    private StatusLoja status;
    private String motivoStatus;

    private double caixa;
    private int operacoesSemSaldo;

    private List<Produto> produtos;
    private List<Venda> historicoVendas;

    public Loja(String nomeLoja, String cnpj, Endereco endereco, String telefone, String email) {

        this.nomeLoja = nomeLoja;
        this.cnpj = cnpj;
        this.endereco = endereco;
        this.telefone = telefone;
        this.email = email;

        this.status = StatusLoja.ATIVA;
        this.caixa = 0.0;
        this.operacoesSemSaldo = 0;

        this.produtos = new ArrayList<>();
        this.historicoVendas = new ArrayList<>();
    }

    public void creditar(double valor) {
        caixa += valor;
        operacoesSemSaldo = 0;

        if (status == StatusLoja.BLOQUEADA) {
            status = StatusLoja.ATIVA;
            motivoStatus = null;
        }
    }

    public boolean debitar(double valor) {
        if (caixa >= valor) {
            caixa -= valor;

            if (caixa == 0) {
                operacoesSemSaldo++;
                verificarBloqueio();
            }
            return true;
        }
        return false;
    }

    private void verificarBloqueio() {
        if (operacoesSemSaldo >= 3) {
            status = StatusLoja.BLOQUEADA;
            motivoStatus = "Caixa zerado após 3 operações";
        }
    }

    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
    }

    public Produto buscarProdutoPorCodigo(String codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }

    public void listarProdutos() {
        if (produtos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhum produto cadastrado.");
            return;
        }

        String lista = "";
        for (Produto p : produtos) {
            lista += p.toString() + "\n";
        }

        JOptionPane.showMessageDialog(null, lista, "Produtos", JOptionPane.INFORMATION_MESSAGE);
    }

    public void editarProduto(String codigo) {
        Produto produto = buscarProdutoPorCodigo(codigo);
        if (produto == null) {
            JOptionPane.showMessageDialog(null, "Produto não encontrado!");
            return;
        }

        String novoNome = JOptionPane.showInputDialog("Novo nome:", produto.getCodigo());
        String precoStr = JOptionPane.showInputDialog("Novo preço:", produto.getPrecoVenda());
        double novoPreco = Double.parseDouble(precoStr);

        produto.setPrecoVenda(novoPreco);
        JOptionPane.showMessageDialog(null, "Produto atualizado com sucesso!");
    }

    public void removerProduto(String codigo) {
        Produto produto = buscarProdutoPorCodigo(codigo);
        if (produto != null) {
            produtos.remove(produto);
            JOptionPane.showMessageDialog(null, "Produto removido com sucesso!");
        } else {
            JOptionPane.showMessageDialog(null, "Produto não encontrado!");
        }
    }

    public boolean validarCompraCliente(Cliente cliente) {
        ContaBancaria conta = cliente.getConta();
        if (conta == null) {
            JOptionPane.showMessageDialog(null, "Cliente não possui conta!");
            return false;
        }
        if (!conta.isAtiva()) {
            JOptionPane.showMessageDialog(null, "Conta do cliente está inativa!");
            return false;
        }
        return true;
    }

    public boolean realizarVenda(String codigoProduto, int quantidade, Cliente cliente) {

        if (status != StatusLoja.ATIVA) {
            JOptionPane.showMessageDialog(null, "Loja não está ativa!");
            return false;
        }

        if (!validarCompraCliente(cliente)) return false;

        Produto produto = buscarProdutoPorCodigo(codigoProduto);
        if (produto == null) {
            JOptionPane.showMessageDialog(null, "Produto não encontrado!");
            return false;
        }

        if (produto.getQuantidadeEstoque() < quantidade) {
            JOptionPane.showMessageDialog(null, "Estoque insuficiente!");
            return false;
        }

        ContaBancaria contaCliente = cliente.getConta();
        double total = produto.getPrecoVenda() * quantidade;

        try {
            contaCliente.sacar(total);
            contaCliente.registrarHistorico(
                    "Compra na loja " + nomeLoja + " no valor de R$ " + total
            );

            creditar(total);
            produto.baixarEstoque(quantidade);

            Venda venda = new Venda(produto, quantidade, cliente.getNome());
            historicoVendas.add(venda);

            JOptionPane.showMessageDialog(null, "Venda realizada com sucesso!");
            return true;

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
            return false;
        }
    }

    public boolean finalizarCompraFornecedor(Compra compra, boolean primeiraCompra) {

        double valorCompra = compra.getValorTotal();

        if (status == StatusLoja.BLOQUEADA) {
            JOptionPane.showMessageDialog(null,
                    "Loja bloqueada! Compra não permitida.");
            return false;
        }

        if (!primeiraCompra && caixa < valorCompra) {
            status = StatusLoja.PENDENTE;
            motivoStatus = "Saldo insuficiente para compra de fornecedor";

            JOptionPane.showMessageDialog(null,
                    "Saldo insuficiente. Loja ficou PENDENTE.");
            return false;
        }

        caixa -= valorCompra;
        JOptionPane.showMessageDialog(null,
                "Compra de fornecedor realizada com sucesso!");
        return true;
    }

    public void listarVendas() {
        if (historicoVendas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nenhuma venda registrada.");
            return;
        }

        String lista = "";
        for (Venda v : historicoVendas) {
            lista += v.toString() + "\n";
        }

        JOptionPane.showMessageDialog(null, lista, "Histórico de Vendas",
                JOptionPane.INFORMATION_MESSAGE);
    }

    public StatusLoja getStatus() {
        return status;
    }

    public String getMotivoStatus() {
        return motivoStatus;
    }

    public double getCaixa() {
        return caixa;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }
}
