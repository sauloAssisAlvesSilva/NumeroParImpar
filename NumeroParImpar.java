import java.util.Scanner;

public class NumeroParImpar {
    public static void main (String[] args ) {
        System.out.println("Número Par ou Ímpar");
        
        Scanner scanner = new Scanner(System.in);

        // loop de 10 vezes
        for (int i = 1; i <= 5; i++) {

            System.out.println("\nExecução " + i);

            //Dados de entrada
            System.out.print("Digite o número: ");
            int numero = scanner.nextInt();

            int resto = numero % 2;

            //Dados de saída
            if (resto == 0) {
                System.out.println("O número informado é par.");
            } else {
                System.out.println("O número informado é ímpar.");
            }
        }

        scanner.close();
        System.out.println("\nPrograma encerrado após 5 execuções.");
    }
}