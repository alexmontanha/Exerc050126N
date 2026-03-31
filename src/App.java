import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        int numero;
        int restoDivisao;
        String parImpar;
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número inteiro: ");
        numero = scanner.nextInt();
        scanner.close();
        restoDivisao = numero % 2;
        if (restoDivisao == 0) {
            parImpar = "par";
        } else {
            parImpar = "ímpar";
        }
        System.out.println("O número " + numero + " é " + parImpar + ".");

    }
}
