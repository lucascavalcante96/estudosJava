package EstruturaSequencial;

import java.util.Locale;
import java.util.Scanner;

/*
Faça um programa que pergunte quanto você ganha por hora e o número de horas
trabalhadas no mês. Calcule e mostre o total do seu salário no referido mês,
sabendo-se que são descontados 11% para o Imposto de Renda, 8% para o INSS e
5% para o sindicato, faça um programa que nos dê:

salário bruto.
quanto pagou ao INSS.
quanto pagou ao sindicato.
o salário líquido.
calcule os descontos e o salário líquido, conforme a tabela abaixo:
+ Salário Bruto : R$
- IR (11%) : R$
- INSS (8%) : R$
- Sindicato ( 5%) : R$
= Salário Liquido : R$
Obs.: Salário Bruto - Descontos = Salário Líquido.
 */
public class Ex013 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor que você ganha por hora: ");
        double valorHora = sc.nextDouble();
        System.out.print("Digite quantas horas você trabalhou no mês: ");
        int horasTrabalhadas = sc.nextInt();

        double salarioBruto = valorHora * horasTrabalhadas;
        double impostoDeRenda = salarioBruto * 0.11;
        double inss = salarioBruto * 0.08;
        double sindicato =  salarioBruto * 0.05;
        double salarioLiquido = salarioBruto - impostoDeRenda - inss - sindicato;

        System.out.println("+ Salário Bruto: " + salarioBruto);
        System.out.println("- Imposto Renda: " + impostoDeRenda);
        System.out.println("- Inss: " + inss);
        System.out.println("- Sindicato: " + sindicato);
        System.out.println("= Salario Liquido: " + salarioLiquido);

        sc.close();
    }
}
