package estruturaControle.condicional.ifelse;

import java.util.Scanner;

public class Aula2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite o nome: ");
        var name  = sc.next();
        System.out.println("Digite a sua idade: ");
        var age = sc.nextInt();
        System.out.println("Você é emancipado? (s/n)");
        var isEmancipated = sc.next().equalsIgnoreCase("s");

        var canDrive = (age >= 18) || (age >= 16 && isEmancipated);

        var message = canDrive ?
                name + ", você pode dirigir \n":
                name + ", você não pode dirigir \n";

        System.out.println(message);

    }
}
