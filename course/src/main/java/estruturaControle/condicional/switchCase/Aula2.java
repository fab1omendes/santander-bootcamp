package estruturaControle.condicional.switchCase;

import java.util.Scanner;

public class Aula2 {
    static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Informe um número de 1 a 7: ");
        int option = input.nextInt();

        switch (option) {
            case 1, 7 -> System.out.println("Fim de semana");
            case 2 -> System.out.println("Segunda");
            case 3 -> System.out.println("Terça");
            case 4 -> System.out.println("Quarta");
            case 5 -> System.out.println("Quinta");
            case 6 -> System.out.println("Sexta");
            default -> System.out.println("Opção inválida");

        }
    }
}
