public class Recursividade {

    // Exercício 4: somaVetor()
    public static int somaVetor(int[] vetor, int n) {
        if (n <= 0) {
            return 0; // caso base
        }
        return vetor[n - 1] + somaVetor(vetor, n - 1);
    }

    // Exercício 5: decimalParaBinario()
    public static String decimalParaBinario(int decimal) {
        if (decimal == 0 || decimal == 1) {
            return String.valueOf(decimal); // caso base
        }
        return decimalParaBinario(decimal / 2) + (decimal % 2);
    }
}
