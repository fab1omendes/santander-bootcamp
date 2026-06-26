package fundamentosLinguagem.exercise.exercise1;

import java.time.OffsetDateTime;
import java.util.Scanner;

public class Main {
    static void main(String[] args){
        var scanner = new Scanner(System.in);
        System.out.println("Informe o seu nome: ");
        var name  = scanner.nextLine();
        System.out.println("Informe o seu ano de nascimento: ");
        var year = scanner.nextInt();

        int age = OffsetDateTime.now().getYear() - year;
        System.out.printf("Olá %s, você tem %s anos\n", name, age);
    }
}
