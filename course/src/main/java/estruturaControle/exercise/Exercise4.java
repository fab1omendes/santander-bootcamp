package estruturaControle.exercise;

import java.util.Scanner;

public class Exercise4 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Digite o numero inicial: ");
        int num = input.nextInt();

        while (true) {

            System.out.print("Digite outro número: ");
            int num2 = input.nextInt();

            if (num2 < num) {
                System.out.println("Número ignorado");
                continue;
            }

            if (num2 % num != 0) {
                System.out.println("Programa encerrado, o número "
                        + num2 + " não é múltiplo de " + num);
                break;
            }
        }

    }

}

