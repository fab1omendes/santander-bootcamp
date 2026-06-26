package fundamentosLinguagem.operadores.aritmeticos.aula3;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        var scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro valor: ");
        int value1 = scanner.nextInt();

        System.out.printf("A raiz quadrada de %s é %s\n", value1, Math.sqrt(value1));

        System.out.printf("A potência de %s é %s\n", value1, Math.pow(value1, 10));
    }
}
