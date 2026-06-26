package estruturaControle.condicional.ifelse;

import java.util.Scanner;

public class Aula1 {
    static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe o seu nome: ");
        var name = sc.next();
        System.out.println("Informe a sua idade: ");
        var age = sc.nextInt();
        System.out.println("Você é emancipado? (s/n)");
        var isEmancipated = sc.next().equalsIgnoreCase("s");
        if (age >= 18) {
            System.out.printf("Olá, %s, você têm %s anos, e já pode dirigir \n", name, age);
        }else if (age >= 16 && isEmancipated) {
            System.out.printf("Olá, %s, você têm %s anos, porém pode dirigir pois é Emancipado \n", name, age);
        }else{
            System.out.printf("%s, você só tem %s anos e não pode dirigir :( \n", name, age);
        }
        System.out.println("Fim da execução!");

    }
}
