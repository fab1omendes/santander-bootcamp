package classeEncapsulamento.ex1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ContaBancaria contaBancaria = new ContaBancaria();

        contaBancaria.criarConta();

        boolean continuar = true;
        while (continuar) {
            System.out.println("\n--- MENU ---");
            System.out.println("Opção 1: Consultar saldo");
            System.out.println("Opção 2: Consultar cheque especial");
            System.out.println("Opção 3: Depositar dinheiro");
            System.out.println("Opção 4: Sacar dinheiro");
            System.out.println("Opção 5: Pagar um boleto");
            System.out.println("Opção 6: Verificar se a conta está usando o cheque especial");
            System.out.println("Opção 7: Sair");
            System.out.println("Digite uma opção: ");


            // Se o usuário NÃO digitou um número inteiro...
            if (!input.hasNextInt()) {
                System.out.println("Erro: Você deve digitar apenas números inteiros para o menu!\n");
                input.next(); // Limpa o texto inválido digitado (evita loop infinito)
                continue;     // Pula o switch e volta para o início do menu while
            }

            int option = input.nextInt();

            if (option >= 8) {
                  System.out.println("Opção inválida!");
            }

            switch (option) {

                case 1:
                    contaBancaria.consultarSaldo();
                    break;
                case 2:
                    contaBancaria.consultarChequeEspecial();
                    break;
                case 3:
                    contaBancaria.depositarDinheiro();
                    break;
                case 4:
                    contaBancaria.sacarDinheiro();
                    break;
                case 5:
                    System.out.println("opção 5");
                    break;
                case 6:
                    contaBancaria.verificarChequeEspecial();
                    break;
                case 7:
                    System.exit(0);
                    break;

            }
        }
        input.close();
    }

}
