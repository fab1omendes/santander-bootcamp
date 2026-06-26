package estruturaControle.exercise;

import java.util.Scanner;

public class Exercise1 {
    static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.println("Digite um número: ");
        var num = input.nextInt();

        for (int i = 1; i <= 10; i++){
            System.out.printf("%s x %s = %s\n", num, i, (num * i));
        }
    }
}
