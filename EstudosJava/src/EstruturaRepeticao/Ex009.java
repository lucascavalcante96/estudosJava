package EstruturaRepeticao;

/*
Desenvolva um gerador de tabuada, capaz de gerar a tabuada de qualquer
número inteiro entre 1 a 10. O usuário deve informar de qual numero ele
deseja ver a tabuada. A saída deve ser conforme o exemplo abaixo:

Tabuada de 5:
5 X 1 = 5
5 X 2 = 10
...
5 X 10 = 50
 */

import java.util.Scanner;

public class Ex009 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int numero = sc.nextInt();
        System.out.printf("Tabuada de %d\n", numero);
        for(int contador = 1; contador <= 10; contador++){
            int resultado = numero * contador;
            System.out.printf("%d X %d = %d\n", numero, contador, resultado);
        }
        sc.close();

    }
}
