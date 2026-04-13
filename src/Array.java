import java.util.Scanner;
import java.util.Locale;

public class Array {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double[] temperaturas = new double[7];
        double soma = 0;


        for (int i = 0; i < temperaturas.length; i++) {
            System.out.print("Digite a temperatura do dia " + (i + 1) + ": ");
            temperaturas[i] = sc.nextDouble();
            soma += temperaturas[i];
        }

        int media = (int) (soma / temperaturas.length);
        int menor = (int) temperaturas[0];
        int maior = (int) temperaturas[0];
         for (int i = 0; i < temperaturas.length; i++) {
             if ( temperaturas[i] < menor){
                 menor = (int) temperaturas[i];
             }
             if (temperaturas[i] > maior){
                 maior = (int) temperaturas[i];
             }


         }
        System.out.println("A media temperatura foi: " + media);
        System.out.println("A menor temperatura foi: " + menor);
        System.out.println("A maior temperatura foi: " + maior);
    }
}