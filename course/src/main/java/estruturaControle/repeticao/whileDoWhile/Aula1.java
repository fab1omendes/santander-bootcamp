package estruturaControle.repeticao.whileDoWhile;

import javax.swing.*;
import java.util.Scanner;

public class Aula1 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        var name = "";
        while(!name.equals("exit")){
           System.out.println("Informe um nome");
           name = sc.next();
           System.out.println(name);


        }
    }
}
