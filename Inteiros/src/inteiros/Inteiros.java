package inteiros;

import java.util.ArrayList;
import java.util.Scanner;

public class Inteiros {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        // Solicita 10 números ao usuário
        System.out.println("Digite 10 números inteiros:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i+1) + ": ");
            numeros.add(scan.nextInt());
        }

        // Calculando soma, média e maior número
        int soma = 0;
        int maior = numeros.get(0);

        for (int num : numeros) {
            soma += num;
            if (num > maior) {
                maior = num;
            }
        }

        double media = (double) soma / numeros.size();

        // Resultados
        System.out.println("\nResultados:");
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + media);
        System.out.println("Maior número: " + maior);

        scan.close();
    }
}


