package estruturaControle.exercise;

import java.util.Scanner;

public class Exercise2 {
    static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Digite seu peso: ");
        double peso = input.nextDouble();
        System.out.println("Digite sua altura: ");
        double altura = input.nextDouble();

        double imc = peso/(altura*altura);

        if (imc <= 18.5){
            System.out.printf("Abaixo do peso, imc = %s\n", imc);
        } else if (imc >= 18.6 && imc <= 24.9) {
            System.out.printf("Peso ideal, imc = %s\n", imc);
        } else if (imc >= 25 && imc <= 29.9) {
            System.out.printf("Levemente acima do peso, imc = %s\n", imc);
        } else if (imc >= 30.0 && imc <=34.9) {
            System.out.printf("Obsedidade Grau I, imc = %s\n", imc);
        }else if (imc >= 35.9 && imc <=39.9) {
            System.out.printf("Obsedidade Grau II (Severa), imc = %s\n", imc);
        }else if (imc >= 40) {
            System.out.printf("Obsedidade III (Mórbida), imc = %s\n", imc);
        }

    }
}
