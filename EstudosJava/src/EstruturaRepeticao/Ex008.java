package EstruturaRepeticao;

/*
Faça um programa que receba dois números inteiros e gere os
números inteiros que estão no intervalo compreendido por eles.
 */

import java.util.Scanner;

public class Ex008 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int num1 = input.nextInt();
        System.out.print("Digite outro número: ");
        int num2 = input.nextInt();
        int soma = 0;

        for (int i = num1+1; i < num2; i++) {
            System.out.println(i);
            soma += i;
        }

        System.out.printf("A soma dos números entre %d e %d é %d\n", num1, num2, soma);
    }
}
