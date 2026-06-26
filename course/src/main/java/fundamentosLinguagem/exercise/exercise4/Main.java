package fundamentosLinguagem.exercise.exercise4;

import java.util.Scanner;

public class Main {
    static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Informe o nome da primeira pessoa: ");
        String name1 = sc.nextLine();
        System.out.println("Informe a idade da primeira pessoa: ");
        Integer idade1 = sc.nextInt();
        sc.nextLine();

        System.out.println("Informe o nome da segunda pessoa: ");
        String name2 = sc.nextLine();
        System.out.println("Informe a idade da segunda pessoa: ");
        Integer idade2 = sc.nextInt();

        System.out.printf("A diferença de idade entre %s e %s é de %s anos\n", name1, name2, Math.abs(idade1 - idade2));


   }
}
