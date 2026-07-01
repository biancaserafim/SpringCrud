public class ListaEncadeada {

    No inicio; // primeiro nó da lista

    // insere um valor no final (só pra montar listas de teste)
    public void inserirFinal(int valor) {
        No novo = new No(valor);

        if (inicio == null) {
            inicio = novo;
            return;
        }

        No atual = inicio;
        while (atual.proximo != null) {
            atual = atual.proximo;
        }
        atual.proximo = novo;
    }

    // Exercício 1: pesquisa()
    public int pesquisa(int dado) {
        No atual = inicio;

        while (atual != null) {
            if (atual.valor == dado) {
                return 1; // achou
            }
            atual = atual.proximo;
        }

        return 0; // não achou
    }

    // Exercício 2: estaEmOrdemCrescente()
    public boolean estaEmOrdemCrescente() {
        if (inicio == null || inicio.proximo == null) {
            return true;
        }

        No atual = inicio;
        while (atual.proximo != null) {
            if (atual.valor > atual.proximo.valor) {
                return false; // achou inversão
            }
            atual = atual.proximo;
        }

        return true;
    }

    // Exercício 3: removerPares()
    public void removerPares() {

        while (inicio != null && inicio.valor % 2 == 0) {
            inicio = inicio.proximo; // remove pares no início
        }

        if (inicio == null) {
            return;
        }

        No anterior = inicio;
        No atual = inicio.proximo;

        while (atual != null) {
            if (atual.valor % 2 == 0) {
                anterior.proximo = atual.proximo; // pula o par
            } else {
                anterior = atual;
            }
            atual = atual.proximo;
        }
    }

    // só pra visualizar o resultado no console
    public void imprimir() {
        No atual = inicio;
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }
}
