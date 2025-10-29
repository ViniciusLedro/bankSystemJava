import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String nome = "Vinícius de Oliveira";
        String tipoConta = "Corrente";
        double saldo = 1500.00;

        System.out.println("***************************");
        System.out.println("\nNome do cliente: " + nome);
        System.out.println("Tipo conta: " + tipoConta);
        System.out.println("Saldo atual: R$" + saldo);
        System.out.println("\n***************************");

        int opcao = 0;
        Scanner leitura = new Scanner(System.in);

        while (opcao != 4) {
            System.out.println("\nOperações");
            System.out.println("\n1- Consultar saldo");
            System.out.println("2- Receber valor");
            System.out.println("3- Transferir valor");
            System.out.println("4- Sair");

            System.out.print("\nDigite a opção desejada: ");
            opcao = leitura.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println("Olá " + nome + ", seu saldo atualizado é R$" + saldo);
                    break;

                case 2:
                    System.out.print("Digite o valor para receber: ");
                    double receber = leitura.nextDouble();
                    saldo += receber;
                    System.out.println("Seu novo saldo é R$" + saldo);
                    break;

                case 3:
                    System.out.print("Digite o valor para transferir: ");
                    double saque = leitura.nextDouble();

                    if (saque > saldo) {
                        System.out.println("Saldo insuficiente! Você tem apenas R$" + saldo);
                    } else {
                        saldo -= saque;
                        System.out.println("Transferência realizada com sucesso! Novo saldo: R$" + saldo);
                    }
                    break;

                case 4:
                    System.out.println("Encerrando...");
                    break;

                default:
                    break;
            }
        }

        leitura.close();
    }
}
