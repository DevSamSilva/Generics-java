package app;

import java.util.Scanner;

import model.ImprimeServico;

public class app {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Digite a quantidade");
        int qtd = sc.nextInt();

        ImprimeServico<Integer> is = new ImprimeServico<>();

        for (int i = 0; i < qtd; i++) {
            Integer valor = sc.nextInt();
            is.adicionar(valor);
        }

        is.imprimir();
        Integer x = is.primeiro();
        System.out.println("Primeiro: " + x);
        sc.close();

    }
}
