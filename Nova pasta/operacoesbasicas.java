import java.util.Scanner;

public class operacoesbasicas {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o primeiro número inteiro: ");
        int num1 = scanner.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int num2 = scanner.nextInt();

        int soma = num1 + num2;
        int subtracao = num1 - num2;
        int multiplicacao = num1 * num2;

        
        double divisao = 0;
        if (num2 != 0) {
            divisao = (double) num1 / num2;
        }

        System.out.println("Soma: " + soma);
        System.out.println("Subtração: " + subtracao);
        System.out.println("Multiplicação: " + multiplicacao);

        if (num2 != 0) {
            System.out.println("Divisão: " + divisao);
        } else {
            System.out.println("Divisão: impossível dividir por zero.");
        }

        scanner.close();
    }
}