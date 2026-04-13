import java.util.Scanner;

public class Modularização {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Calculadora de Áreas ---");


        exibirAreaQuadrado(5);
        exibirAreaRetangulo(10, 2);

        System.out.print("Digite o raio do círculo: ");
        double raio = scanner.nextDouble();

        // Chamada de um método que retorna um valor
        double areaCirculo = calcularAreaCirculo(raio);
        System.out.printf("A área do círculo é: %.2f%n", areaCirculo);

        scanner.close();
    }

    /**
     * Módulo para calcular e exibir a área de um quadrado.
     * param lado Comprimento do lado
     */
    public static void exibirAreaQuadrado(double lado) {
        double area = lado * lado;
        System.out.println("A área do quadrado é: " + area);
    }

    /**
     * Módulo para calcular e exibir a área de um retângulo.
     */
    public static void exibirAreaRetangulo(double base, double altura) {
        double area = base * altura;
        System.out.println("A área do retângulo é: " + area);
    }

    /**
     * Módulo que calcula a área do círculo e RETORNA o valor.
     * param raio Raio do círculo
     * return double área calculada
     */
    public static double calcularAreaCirculo(double raio) {
        return Math.PI * Math.pow(raio, 2);
    }
}