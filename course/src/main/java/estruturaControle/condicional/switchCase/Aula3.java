package estruturaControle.condicional.switchCase;

import java.util.Scanner;

public class Aula3 {
    static void main(String args[]) {
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um número de 1 a 7: ");
        var option = input.nextInt();

        var message = switch (option){
            case 1, 7 -> {
                var day = option == 1 ? "Domingo" : "Sábado";
                yield String.format("Hoje é %s, fim de semana", day);
            }
            case 2 -> "Segunda";
            case 3 -> "Terça";
            case 4 -> "Quarta";
            case 5 -> "Quinta";
            case 6  -> "Sexta";
            default -> "Opção inválida";
        };
        System.out.println(message);
    }
}
