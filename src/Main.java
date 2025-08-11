import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor do saque (mínimo R$10 e máximo R$600): ");
        int saque = sc.nextInt();

        if (saque < 10 || saque > 600) {
            System.out.println("Valor inválido! O saque deve ser entre R$10 e R$600.");
            return;
        }
        int notas100 = saque / 100;
        saque %= 100;

        int notas50 = saque / 50;
        saque %= 50;

        int notas10 = saque / 10;
        saque %= 10;

        int notas5 = saque / 5;
        saque %= 5;

        int notas1 = saque;

        System.out.println("Notas fornecidas:");
        if (notas100 > 0) System.out.println(notas100 + " nota(s) de R$100");
        if (notas50 > 0) System.out.println(notas50 + " nota(s) de R$50");
        if (notas10 > 0) System.out.println(notas10 + " nota(s) de R$10");
        if (notas5 > 0) System.out.println(notas5 + " nota(s) de R$5");
        if (notas1 > 0) System.out.println(notas1 + " nota(s) de R$1");
    }
}
