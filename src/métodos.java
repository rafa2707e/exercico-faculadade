
import java.util.Scanner;

public class métodos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        exibirMenu();
        int opcao = sc.nextInt();

        if (opcao == 1) {
            System.out.print("Digite o valor em R$: ");
            double real = sc.nextDouble();
            System.out.print("Digite a cotação do Dólar: ");
            double cotacao = sc.nextDouble();


            double resultado = converterDolar(real, cotacao);
            System.out.printf("O valor convertido é: $%.2f\n", resultado);

        } else if (opcao == 2) {
            System.out.print("Digite a temperatura em Celsius: ");
            double c = sc.nextDouble();


            double f = converterCelsius(c);
            System.out.println("A temperatura em Fahrenheit é: " + f);
        } else {
            System.out.println("Opção inválida.");
        }

        sc.close();
    }



    public static void exibirMenu() {
        System.out.println("---------------------------");
        System.out.println("    SISTEMA CONVERSOR      ");
        System.out.println("---------------------------");
        System.out.println("1 - Converter Real para Dólar");
        System.out.println("2 - Converter Celsius para Fahrenheit");
        System.out.print("Escolha uma opção: ");
    }

    public static double converterDolar(double reais, double cotacao) {
        double resultado = reais / cotacao;
        return resultado;
    }

    public static double converterCelsius(double celsius) {

        double resultado = (celsius * 1.8) + 32;


        return resultado;
    }
}