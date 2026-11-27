// Questão 05 — Converter decimal para binário (recursivo)
public class Questao05 {

    // Divide o número por 2 até chegar em 0 ou 1;
    // os restos, lidos de trás para frente, formam o binário.
    public static String decimalParaBinario(int n) {
        if (n < 2) {
            return String.valueOf(n);
        }
        return decimalParaBinario(n / 2) + (n % 2);
    }

    public static void main(String[] args) {
        System.out.println("10 em binario: " + decimalParaBinario(10)); // 1010
        System.out.println("13 em binario: " + decimalParaBinario(13)); // 1101
        System.out.println("0 em binario: " + decimalParaBinario(0));   // 0
    }
}
