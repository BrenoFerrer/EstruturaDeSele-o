import java.util.Scanner;

public class Ex06 {
    public static void main(String[] args) {
        Scanner ent = new Scanner(System.in);

        String turno;

        System.out.println(" Qual o seu turno? ");
        turno = ent.next();

        if (turno.equals("manhã")){
            System.out.println("Das 7h às 12h");

        }
        else if (turno.equals("tarde")) {
            System.out.println(" Das 13h às 18h");
        }
        else if (turno.equals("noite")) {
            System.out.printf("Das 19h ás 23h");
        }
        else {
            System.out.println("Turno Inválido");
        }

    }


}



