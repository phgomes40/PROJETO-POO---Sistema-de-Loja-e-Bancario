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

public class Main {

    public static void main(String[] args) {

        ArmazenamentoDados banco = new ArmazenamentoDados();
        SistemaLoja sistemaLoja = new SistemaLoja(banco);

        while (true) {

            String opcao = JOptionPane.showInputDialog(""
                    + "=========MENU=========\n"
                    + "[1] Sistema Bancário \n"
                    + "[2] Sistema da Loja \n"
                    + "[0] Sair");
            if (opcao == null) break;

            switch (opcao) {
                case "1":
                    String opcBanco = JOptionPane.showInputDialog( ""
                            + "=========BANCO=========\n"
                            + "[1] Criar Conta Bancária\n"
                            + "[2] Listar Contas\n "
                            + "[3] Depositar\n "
                            + "[4] Sacar"
                    );

                    if (opcBanco == null) break;

                    switch (opcBanco) {

                        case "1":
                            String nome = JOptionPane.showInputDialog("Nome do titular:");
                            String cpf = JOptionPane.showInputDialog("CPF:");
                            String email = JOptionPane.showInputDialog("Email:");
                            String endereco = JOptionPane.showInputDialog("Endereço:");

                            String numeroConta = banco.criarConta(nome, cpf, email, endereco);

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Conta criada com sucesso!\nNúmero da conta: " + numeroConta
                            );
                            break;

                        case "2":
                            banco.listarContas();
                            break;

                        case "3":
                            String contaDep = JOptionPane.showInputDialog("Número da conta:");
                            ContaBancaria contaDeposito = banco.buscarConta(contaDep);

                            if (contaDeposito == null) {
                                JOptionPane.showMessageDialog(null, "Conta não encontrada!");
                                break;
                            }

                            double valorDep = Double.parseDouble(
                                    JOptionPane.showInputDialog("Valor do depósito:")
                            );
                            contaDeposito.depositar(valorDep);
                            break;

                        case "4":
                            String contaSaq = JOptionPane.showInputDialog("Número da conta:");
                            ContaBancaria contaSaque = banco.buscarConta(contaSaq);

                            if (contaSaque == null) {
                                JOptionPane.showMessageDialog(null, "Conta não encontrada!");
                                break;
                            }

                            double valorSaq = Double.parseDouble(
                                    JOptionPane.showInputDialog("Valor do saque:")
                            );
                            contaSaque.sacar(valorSaq);
                            break;

                        default:
                            JOptionPane.showMessageDialog(null, "Opção inválida!");
                    }
                    break;

                case "2":
                    String opcLoja = JOptionPane.showInputDialog( ""
                            + "=========LOJA=========\n"
                            + "[1] Cadastrar Loja\n "
                            + "[2] Administrador\n "
                            + "[3] Cliente \n"
                            + "[4] Compra de Fornecedor"
                    );

                    if (opcLoja == null) break;

                    switch (opcLoja) {

                        case "1":
                            sistemaLoja.cadastrarLoja();
                            break;

                        case "2":
                            String adm = JOptionPane.showInputDialog(""
                                    + "=========ADMINISTRADOR=========\n"
                                    + "[1] Cadastrar Produto\n "
                                    + "[2] Editar Produto\n "
                                    + "[3] Excluir Produto\n"
                                    + "[4] Ver Histórico de Vendas");

                            if (adm == null) break;

                            switch (adm) {
                                case "1": sistemaLoja.cadastrarProduto(); break;
                                case "2": sistemaLoja.editarProduto(); break;
                                case "3": sistemaLoja.removerProduto(); break;
                                case "4": sistemaLoja.listarVendas(); break;
                                default: JOptionPane.showMessageDialog(null, "Opção inválida!");
                            }
                            break;

                        case "3":
                            String cli = JOptionPane.showInputDialog(
                                    "=========CLIENTE=========\n" +
                                    "1 - Listar Produtos\n" +
                                    "2 - Comprar Produto"
                            );

                            if (cli == null) break;

                            switch (cli) {
                                case "1": sistemaLoja.listarProdutos(); break;
                                case "2": sistemaLoja.realizarVenda(); break;
                                default: JOptionPane.showMessageDialog(null, "Opção inválida!");
                            }
                            break;

                        case "4":
                            sistemaLoja.realizarCompraFornecedor();
                            break;

                        default:
                            JOptionPane.showMessageDialog(null, "Opção inválida!");
                    }
                    break;

                case "0":
                    JOptionPane.showMessageDialog(null, "Sistema encerrado.");
                    System.exit(0);

                default:
                    JOptionPane.showMessageDialog(null, "Opção inválida!");
            }
        }
    }
}
