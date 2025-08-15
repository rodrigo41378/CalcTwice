import java.util.Scanner;

public class CalculadoraDobro {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int numero = input.nextInt();
        int dobro = numero * 2;
        System.out.println("O dobro de " + numero + " é: " + dobro);
    }
}
