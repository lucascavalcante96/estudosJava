package EstruturaRepeticao;

public class Ex006 {
    public static void main(String[] args) {
        double paisA = 80000.0;
        double paisB = 200000.0;

        double taxaCrescimentoA = 0.03;
        double taxaCrescimentoB = 0.015;
        int anos = 0;

        while(true){
            if (paisA <= paisB){
                paisA += paisA *  taxaCrescimentoA;
                paisB += paisB * taxaCrescimentoB;
                anos++;
            }else{
                break;
            }
        }

        System.out.printf("Foram necessários %d anos para que fosse alcançado a outra população.", anos);
    }
}
