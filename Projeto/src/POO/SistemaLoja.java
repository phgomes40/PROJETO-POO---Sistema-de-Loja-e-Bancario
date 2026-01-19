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


public class SistemaLoja {

    private Loja loja;
    private ArmazenamentoDados banco; // módulo de contas bancárias

    public SistemaLoja(ArmazenamentoDados banco) {
        this.banco = banco;
    }
    public void cadastrarLoja() {
        String cnpj = JOptionPane.showInputDialog("CNPJ:");
        String nome = JOptionPane.showInputDialog("Nome da Loja:");
        String cep = JOptionPane.showInputDialog("CEP:");
        String estado = JOptionPane.showInputDialog("Estado:");
        String cidade = JOptionPane.showInputDialog("Cidade:");
        String bairro = JOptionPane.showInputDialog("Bairro:");
        String rua = JOptionPane.showInputDialog("Rua:");
        String numero = JOptionPane.showInputDialog("Número:");

        Endereco endereco = new Endereco(cep, estado, cidade, bairro, rua, numero);

        String telefone = JOptionPane.showInputDialog("Telefone:");
        String email = JOptionPane.showInputDialog("Email:");

        loja = new Loja(nome, cnpj, endereco, telefone, email);

        JOptionPane.showMessageDialog(null, "Loja cadastrada com sucesso!");
    }

    public void cadastrarProduto() {
        if (loja == null) {
            JOptionPane.showMessageDialog(null, "Cadastre a loja primeiro!");
            return;
        }

        String codigo = JOptionPane.showInputDialog("Código do produto (4 dígitos):");
        String nome = JOptionPane.showInputDialog("Nome do produto:");
        double precoVenda = Double.parseDouble(
                JOptionPane.showInputDialog("Preço de venda:")
        );
        int quantidade = Integer.parseInt(
                JOptionPane.showInputDialog("Quantidade inicial em estoque:")
        );

        Produto produto = new Produto(codigo, nome, precoVenda, quantidade);
        loja.adicionarProduto(produto);

        JOptionPane.showMessageDialog(null, "Produto cadastrado com sucesso!");
    }

    public void editarProduto() {
        String codigo = JOptionPane.showInputDialog("Código do produto a editar:");
        loja.editarProduto(codigo);
    }

    public void removerProduto() {
        String codigo = JOptionPane.showInputDialog("Código do produto a remover:");
        loja.removerProduto(codigo);
    }

    public void listarProdutos() {
        loja.listarProdutos();
    }
    public void realizarVenda() {
        if (loja == null) {
            JOptionPane.showMessageDialog(null, "Loja não cadastrada!");
            return;
        }

        String numConta = JOptionPane.showInputDialog("Digite o número da conta do cliente:");
        ContaBancaria conta = banco.buscarConta(numConta);

        if (conta == null) {
            JOptionPane.showMessageDialog(null, "Conta não encontrada!");
            return;
        }

        Cliente cliente = new Cliente("Cliente", conta);

        String codigo = JOptionPane.showInputDialog("Código do produto:");
        int quantidade = Integer.parseInt(JOptionPane.showInputDialog("Quantidade:"));

        loja.realizarVenda(codigo, quantidade, cliente);
    }

    public void realizarCompraFornecedor() {
        if (loja == null) {
            JOptionPane.showMessageDialog(null, "Loja não cadastrada!");
            return;
        }

        String nota = JOptionPane.showInputDialog("Número da nota fiscal:");
        Compra compra = new Compra(nota);

        boolean adicionarMais;
        do {
            String codigo = JOptionPane.showInputDialog("Código do produto:");
            String nome = JOptionPane.showInputDialog("Nome do produto:");
            int quantidade = Integer.parseInt(JOptionPane.showInputDialog("Quantidade:"));
            double precoCompra = Double.parseDouble(JOptionPane.showInputDialog("Preço de compra:"));

            Produto produto = loja.buscarProdutoPorCodigo(codigo);
            if (produto == null) {
                produto = new Produto(codigo, nome, precoCompra * 1.3, 0);
            }

            compra.adicionarProduto(produto, quantidade, precoCompra);

            String resp = JOptionPane.showInputDialog("Adicionar mais produtos? (s/n)");
            adicionarMais = resp != null && resp.equalsIgnoreCase("s");
        } while (adicionarMais);

        boolean primeiraCompra = loja.getCaixa() == 0;
        loja.finalizarCompraFornecedor(compra, primeiraCompra);
    }

    // =========================
    // HISTÓRICO DE VENDAS
    // =========================
    public void listarVendas() {
        loja.listarVendas();
    }
}
