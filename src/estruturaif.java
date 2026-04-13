import java.util.Scanner;

public class estruturaif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Seja Bem Vindo a Calculadora de IMC");
        System.out.println("Qual sua altura");

        double altura = sc.nextDouble();

        System.out.println("Qual o seu peso");

        double peso = sc.nextDouble();

        int total = (int) (altura * altura / peso);

        if (total <= 18.5){
            System.out.println("Esta abaixo do peso");
        }
        else if (total == 24.9){
            System.out.println("Esta com o peso normal");
        } else{
            System.out.println("Esta a cima do peso");
        }


    }
}
