import java.util.Scanner;

class No {
    int dado;
    No proximo;

    public No(int dado) {
        this.dado = dado;
        this.proximo = null;
    }
}

class Fila {
    private No inicio;
    private No fim;

    public Fila() {
        this.inicio = null;
        this.fim = null;
    }

    public void enfileirar(int valor) {
        No novoNo = new No(valor);
        if (fim == null) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.proximo = novoNo;
            fim = novoNo;
        }
        System.out.println("Elemento " + valor + " enfileirado com sucesso.");
    }

    public void desenfileirar() {
        if (inicio == null) {
            System.out.println("A fila está vazia. Nada a remover.");
        } else {
            int valorRemovido = inicio.dado;
            inicio = inicio.proximo;
            if (inicio == null) {
                fim = null; 
            }
            System.out.println("Elemento " + valorRemovido + " removido da fila.");
        }
    }

    public void exibirPrimeiro() {
        if (inicio == null) {
            System.out.println("A fila está vazia.");
        } else {
            System.out.println("Primeiro elemento da fila: " + inicio.dado);
        }
    }

    public void exibirFila() {
        if (inicio == null) {
            System.out.println("A fila está vazia.");
        } else {
            System.out.print("Fila: ");
            No atual = inicio;
            while (atual != null) {
                System.out.print(atual.dado + " ");
                atual = atual.proximo;
            }
            System.out.println();
        }
    }

    public boolean estaVazia() {
        return inicio == null;
    }
}

public class atividade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Fila fila = new Fila();
        int opcao;
        int valor;

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1 - Enfileirar");
            System.out.println("2 - Desenfileirar");
            System.out.println("3 - Exibir o primeiro");
            System.out.println("4 - Exibir toda a fila");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor a enfileirar: ");
                    valor = scanner.nextInt();
                    fila.enfileirar(valor);
                    break;
                case 2:
                    fila.desenfileirar();
                    break;
                case 3:
                    fila.exibirPrimeiro();
                    break;
                case 4:
                    fila.exibirFila();
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
