public class Main {

    public static void main(String[] args) {

        ListaEncadeada lista = new ListaEncadeada();
        lista.inserirFinal(2);
        lista.inserirFinal(4);
        lista.inserirFinal(7);
        lista.inserirFinal(10);

        System.out.println("Lista original:");
        lista.imprimir(); // 2 4 7 10

        System.out.println("Pesquisa por 7 -> " + lista.pesquisa(7));   // 1
        System.out.println("Pesquisa por 99 -> " + lista.pesquisa(99)); // 0

        System.out.println("Está em ordem crescente? " + lista.estaEmOrdemCrescente()); // true

        lista.removerPares();
        System.out.println("Lista após remover pares:");
        lista.imprimir(); // 7

        int[] vetor = {1, 2, 3, 4, 5};
        System.out.println("Soma recursiva: " + Recursividade.somaVetor(vetor, vetor.length)); // 15

        System.out.println("13 em binário: " + Recursividade.decimalParaBinario(13)); // 1101
    }
}
