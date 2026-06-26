package estruturaControle.repeticao.repeticaoFor;

import java.util.Scanner;

public class Aula2 {
    static void main(String[] args){

        for (var i = 0; i <= 100; i++){
            if(i % 2 == 0){
                continue;
            }
            System.out.println(i);
        }
    }
}
