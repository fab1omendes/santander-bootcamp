package fundamentosLinguagem.exercise.exercise2;

import java.util.Scanner;

public class Main {
    static void main(String[] args){
        var scanner = new Scanner(System.in);
        System.out.println("Informe a medida do lado do quadrado: ");
        var lado = scanner.nextDouble();

        double area = lado * lado;

        System.out.printf("Á área do quadrado é: %s", area);
    }
}
