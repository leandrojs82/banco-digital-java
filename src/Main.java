import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Banco banco = new Banco("Banco Digital Java");

        Cliente cliente = null;
        Conta contaCorrente = null;
        Conta contaPoupanca = null;

        int opcao;

        do {
            System.out.println("\n=== MENU BANCO DIGITAL ===");
            System.out.println("1 - Criar Cliente");
            System.out.println("2 - Criar Conta Corrente");
            System.out.println("3 - Criar Conta Poupança");
            System.out.println("4 - Depositar");
            System.out.println("5 - Sacar");
            System.out.println("6 - Transferir");
            System.out.println("7 - Extrato Conta Corrente");
            System.out.println("8 - Extrato Conta Poupança");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {

                case 1:
                    scanner.nextLine();
                    System.out.print("Digite o nome do cliente: ");
                    String nome = scanner.nextLine();
                    cliente = new Cliente(nome);
                    System.out.println("Cliente criado com sucesso!");
                    break;

                case 2:
                    if (cliente != null) {
                        contaCorrente = new ContaCorrente(cliente);
                        banco.adicionarConta(contaCorrente);
                        System.out.println("Conta Corrente criada!");
                    } else {
                        System.out.println("Crie um cliente primeiro!");
                    }
                    break;

                case 3:
                    if (cliente != null) {
                        contaPoupanca = new ContaPoupanca(cliente);
                        banco.adicionarConta(contaPoupanca);
                        System.out.println("Conta Poupança criada!");
                    } else {
                        System.out.println("Crie um cliente primeiro!");
                    }
                    break;

                case 4:
                    if (contaCorrente != null) {
                        System.out.print("Valor do depósito: ");
                        double deposito = scanner.nextDouble();
                        contaCorrente.depositar(deposito);
                    } else {
                        System.out.println("Conta Corrente não criada.");
                    }
                    break;

                case 5:
                    if (contaCorrente != null) {
                        System.out.print("Valor do saque: ");
                        double saque = scanner.nextDouble();
                        contaCorrente.sacar(saque);
                    } else {
                        System.out.println("Conta Corrente não criada.");
                    }
                    break;

                case 6:
                    if (contaCorrente != null && contaPoupanca != null) {
                        System.out.print("Valor da transferência: ");
                        double valor = scanner.nextDouble();
                        contaCorrente.transferir(valor, contaPoupanca);
                    } else {
                        System.out.println("Crie as duas contas primeiro.");
                    }
                    break;

                case 7:
                    if (contaCorrente != null) {
                        contaCorrente.imprimirExtrato();
                    } else {
                        System.out.println("Conta Corrente não criada.");
                    }
                    break;

                case 8:
                    if (contaPoupanca != null) {
                        contaPoupanca.imprimirExtrato();
                    } else {
                        System.out.println("Conta Poupança não criada.");
                    }
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        scanner.close();
    }
}
