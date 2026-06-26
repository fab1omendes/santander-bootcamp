package fundamentosLinguagem.operadores.bitwise.aula2;

import java.beans.PropertyEditorSupport;

public class Aula2 {
    static void main(String[] args) {
        var value1 = -9;
        var binary1 = Integer.toBinaryString(value1);
        System.out.printf("Primeiro número da operação %s (representação binária %s)\n", value1, binary1);

        var result = ~value1;
        var binaryResult = Integer.toBinaryString(result);
        System.out.printf(" ~%s = %s (representação binária %s)\n", value1, result, binaryResult);

    }
}
