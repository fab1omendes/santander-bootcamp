package estruturaControle.condicional.switchCase;

import java.util.Scanner;

public class Aula1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Informe um número de 1 até 7: ");
        var option = sc.nextInt();
        switch (option) {
            case 1:
                case 7:
                System.out.println("Fim de semana ugulll");
                break;
            case 2:
                System.out.println("Segunda");
                break;
                case 3:
                    System.out.println("Terça");
                    break;
                    case 4:
                        System.out.println("Quarta");
                        break;
                        case 5:
                            System.out.println("Quinta");
                            break;
                            case 6:
                                System.out.println("Sexta");
                                break;
                                    default:
                                        System.out.println("Opção inválida");

        }
    }
}
