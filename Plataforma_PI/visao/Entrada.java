package visao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Entrada {

    private static final Scanner TECLADO = new Scanner(System.in);

     public static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);

            try {
                int numero = TECLADO.nextInt();
                TECLADO.nextLine();
                return numero;

            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite apenas números.");
                TECLADO.nextLine();
            }
        }
    }

    public static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        String texto = TECLADO.nextLine();

        while (texto.equals("")) {
            System.out.println("Este campo é obrigatório.");
            System.out.print(mensagem);
            texto = TECLADO.nextLine();
        }

        return texto;
    }

    public static boolean confirmar(String mensagem) {
        while (true) {
            System.out.print(mensagem + " (S/N): ");
            String resposta = TECLADO.nextLine();

            if (resposta.equalsIgnoreCase("S")) {
                return true;
            } else if (resposta.equalsIgnoreCase("N")) {
                return false;
            } else {
                System.out.println("Responda apenas S ou N.");
            }
        }
    }

    public static String manterTexto(String campo, String atual) {
        System.out.print(campo + " [" + atual + "]: ");
        String texto = TECLADO.nextLine();

        if (texto.equals("")) {
            return atual;
        }

        return texto;
    }

    
    public static int manterInteiro(String campo, int atual) {
        while (true) {
            System.out.print(campo + " [" + atual + "]: ");

            try {
                int numero = TECLADO.nextInt();
                TECLADO.nextLine();
                return numero;

            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Digite apenas números.");
                TECLADO.nextLine();
            }
        }
    }

}