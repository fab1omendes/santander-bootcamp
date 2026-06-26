package estruturaControle.repeticao.repeticaoFor;

import java.util.Scanner;

public class Aula1 {
    static void main(String args[]) {
        Scanner input = new Scanner(System.in);

        for(;;){
            System.out.println("Digite um nome: ");
            var name = input.nextLine();

            if (name.equalsIgnoreCase("exit")) break;

            System.out.println("Nome: " + name);
        }
    }
}
