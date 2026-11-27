// Questão 10 — Potência usando apenas multiplicação: x^k (sem Math.pow)
public class Questao10 {

    // x^k = x * x^(k - 1), com x^0 = 1
    public static int potencia(int x, int k) {
        if (k == 0) {
            return 1;
        }
        return x * potencia(x, k - 1);
    }

    public static void main(String[] args) {
        System.out.println("3^4 = " + potencia(3, 4)); // 81
        System.out.println("2^10 = " + potencia(2, 10)); // 1024
    }
}
