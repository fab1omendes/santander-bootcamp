package estruturaControle.repeticao.whileDoWhile;

import java.util.Scanner;

public class Aula2 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        var name = "";
        while(true){
           System.out.println("Informe um nome");
           name = sc.next();
           System.out.println(name);

           if (name.equalsIgnoreCase("exit")) break;
           
        }
    }
}
