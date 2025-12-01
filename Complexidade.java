/**
 * Função: Demonstra complexidades básicas
 * Autor: Renan e Germano
 * Data: 30/11/2025
 * Observações: Exemplo educacional para vídeo ED2
 */

public class Complexidade {

    // O(1) – constante
    static int acessoConstante(int[] vetor) {
        return vetor[0]; // sempre um único acesso
    }

    // O(n) – linear
    static int buscaLinear(int[] vetor, int valor) {
        for (int v : vetor) {
            if (v == valor) return v;
        }
        return -1;
    }

    // O(n²) – quadrática
    static void duplaRepeticao(int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(""); // só para gastar tempo
            }
        }
    }

    // O(log n) – busca binária
    static int buscaBinaria(int[] vetor, int valor) {
        int inicio = 0, fim = vetor.length - 1;

        while (inicio <= fim) {
            int meio = (inicio + fim) / 2;

            if (vetor[meio] == valor) return meio;
            else if (vetor[meio] < valor) inicio = meio + 1;
            else fim = meio - 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] vetor = {1, 2, 3, 4, 5, 6, 7, 8, 9};

        System.out.println("O(1): " + acessoConstante(vetor));
        System.out.println("O(n): " + buscaLinear(vetor, 7));
        System.out.println("O(log n): " + buscaBinaria(vetor, 7));
    }
}
