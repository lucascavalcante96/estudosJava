package EstruturaRepeticao;

import java.util.Locale;
import java.util.Scanner;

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
