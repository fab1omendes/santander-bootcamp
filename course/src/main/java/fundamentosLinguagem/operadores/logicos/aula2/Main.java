package fundamentosLinguagem.operadores.logicos.aula2;

import java.util.Scanner;

public class Main {
    static void main(String[] args){
        var scanner = new Scanner(System.in);
        System.out.println("Você pode dirigir? \nQuantos anos você tem?");
        var age = scanner.nextInt();
        var canNotDrive = age < 18;
        if(canNotDrive){
            System.out.println("Você é menor de idade, não pode :(");
        }
        else
            System.out.println("Você pode");
    }
}
