package EstruturaRepeticao;

import java.util.Locale;
import java.util.Scanner;
/*
Supondo que a população de um país A seja da ordem de 80_000
habitantes com uma taxa anual de crescimento de 3% e que a população
de B seja 200_000 habitantes com uma taxa de crescimento de 1.5%.
Faça um programa que calcule e escreva o número de anos necessários
para que a população do país A ultrapasse ou iguale a população do país B,
mantidas as taxas de crescimento.

Altere o programa anterior permitindo ao usuário informar as
populações e as taxas de crescimento iniciais. Valide a entrada e
permita repetir a operação.
 */
public class Ex006 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite a população do pais A: ");
        double paisA = sc.nextDouble();
        System.out.print("Digite a população do pais B: ");
        double paisB = sc.nextDouble();

        System.out.print("Digite a taxa de crescimento do pais A: ");
        double taxaCrescimentoA = sc.nextDouble();
        taxaCrescimentoA = taxaCrescimentoA / 100.0;
        System.out.print("Digite a taxa de crescimento do pais B: ");
        double taxaCrescimentoB = sc.nextDouble();
        taxaCrescimentoB = taxaCrescimentoB / 100.0;
        int anos = 0;

        while(true){
            if (paisA <= paisB){
                paisA += taxaDeCrescimento(paisA, taxaCrescimentoA);
                paisB += taxaDeCrescimento(paisB, taxaCrescimentoB);
                anos++;
            }else{
                break;
            }
        }

        System.out.printf("Foram necessários %d anos para que fosse alcançado a outra população.", anos);
    }
    public static double taxaDeCrescimento(double populacao, double taxaDeCrescimento){
        double crescimento = populacao * taxaDeCrescimento;
        return crescimento;
    }
}
