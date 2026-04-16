import java.util.Scanner;

public class exercicio02 {
    public static void main(String[] args) {
        Scanner ent = new Scanner(System.in);

        int diaria;
        double conta;
        double taxa;


        System.out.println("Total de diarias --> ");
        diaria = ent.nextInt();

        if (diaria > 15){ // SE AQUI FOR VERDADEIRO, OS CÓDIGOS ABAIXO SÃO AUTOMATICAMENTE DESCARTADOS

            taxa = 15.50;
        }
        else if (diaria == 15){
            taxa = 36;
        }
        else {
            taxa = 58;
        }

        conta = diaria * (250 + taxa);
        System.out.println(" Conta --> R$ " +conta);








    }
}
