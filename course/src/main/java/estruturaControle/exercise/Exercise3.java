package estruturaControle.exercise;

import java.util.Scanner;

public class Exercise3 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        var num1 = input.nextInt();
        System.out.println("Digite um numero maior que o primeiro: ");
        var num2 = input.nextInt();

        System.out.println("Digite a opção impar (1) ou par (2): ");
        var option = input.nextInt();

        switch (option) {
            case 1:
                for (int i = num2; i >= num1; i--) {
                    if (i % 2 == 1) {
                        System.out.println(i);
                    }
                }
                break;
                case 2:
                    for (int i = num2; i <= num1; i--) {
                        if (i % 2 == 0) {
                            System.out.println(i);
                        }
                    }
                    break;
        }

    }
}
