package estruturaControle.repeticao.whileDoWhile;

import java.util.Scanner;

public class Aula3 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        var name = "";
        do{
           System.out.println("Informe um nome");
           name = sc.next();
           System.out.println(name);

            if (name.equalsIgnoreCase("exit")) break;

        }
        while(true);
    }
}
