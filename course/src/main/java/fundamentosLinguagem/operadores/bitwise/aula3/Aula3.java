package fundamentosLinguagem.operadores.bitwise.aula3;

public class Aula3 {
    static void main(String args[]) {
        var value1 = 9;
        var binary1 = Integer.toBinaryString(value1);
        System.out.printf("Primeiro número da operação %s (representação binária %s)\n", value1, binary1);

        var value2 = 2;
        var binary2 = Integer.toBinaryString(value2);
        System.out.printf("Segundo número da operação %s (representação binária %s)\n", value2, binary2);

        var result = value1 << value2;
        var binaryResult = Integer.toBinaryString(result);
        System.out.printf(" %s << %s = %s (representação binária %s)\n", value1, value2, result, binaryResult);
        /*
        var result2 = value1 | value2;
        var binaryResult2 = Integer.toBinaryString(result2);
        System.out.printf(" %s | %s = %s (representação binária %s)\n", value1, value2, result2, binaryResult2);

        var result3 = value1 ^ value2;
        var binaryResult3 = Integer.toBinaryString(result3);
        System.out.printf(" %s ^ %s = %s (representação binária %s)\n", value1, value2, result3, binaryResult3);
        */
    }
}

