// Questão 06 — Potência recursiva: x^n
public class Questao06 {

    // x^n = x * x^(n - 1), com x^0 = 1
    public static int potencia(int x, int n) {
        if (n == 0) {
            return 1;
        }
        return x * potencia(x, n - 1);
    }

    public static void main(String[] args) {
        System.out.println("2^3 = " + potencia(2, 3)); // 8
        System.out.println("5^2 = " + potencia(5, 2)); // 25
    }
}
