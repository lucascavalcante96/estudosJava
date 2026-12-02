package EstruturaRepeticao;

import java.util.Scanner;
/*
Faça um programa que leia 5 números e informe o maior número.
 */
public class Ex004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero;
        System.out.print("Digite um numero: ");
        numero = sc.nextInt();
        int maiorNumero = numero;
        for (int i = 0; i < 4; i++) {
            System.out.print("Digite um numero: ");
            numero = sc.nextInt();
            if (numero > maiorNumero) {
                maiorNumero = numero;
            }
        }
        System.out.println("O maior número foi: " + maiorNumero);
    }
}
