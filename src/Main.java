import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcao;

        System.out.println("Use apenas os números de 1 a 4, caso deseje finalizar aperte 5");
        do {
            limparTela();
            System.out.println("=== CALCULADORA SIMPLES ===");
            System.out.println("Escolha uma operação:");
            System.out.println("1 - Somar");
            System.out.println("2 - Subtrair");
            System.out.println("3 - Multiplicar");
            System.out.println("4 - Dividir");
            System.out.println("5 - Sair");

            System.out.print("Digite a opção: ");
            opcao = entrada.nextInt();

            if (opcao == 5) {
                System.out.println("Saindo... Até mais!");
                break;
            }

            System.out.print("Digite o primeiro número: ");
            double num1 = entrada.nextDouble();

            System.out.print("Digite o segundo número: ");
            double num2 = entrada.nextDouble();

            double resultado = 0;

            switch (opcao) {
                case 1:
                    resultado = num1 + num2;
                    break;
                case 2:
                    resultado = num1 - num2;
                    break;
                case 3:
                    resultado = num1 * num2;
                    break;
                case 4:
                    if (num2 != 0) {
                        resultado = num1 / num2;
                    } else {
                        System.out.println("Não é possível dividir por zero!");
                        continue; // Volta para o início do loop
                    }
                    break;
                default:
                    System.out.println("Opção inválida!");
                    continue; // Volta para o início do loop
            }

            System.out.println("Resultado: " + resultado);
            System.out.print("\nPressione Enter para continuar...");
            entrada.nextLine(); // Consumir a quebra de linha
            entrada.nextLine(); // Espera o usuário apertar Enter para continuar

        } while (true); // O loop vai continuar até o usuário escolher sair

        entrada.close();
    }

           //    Função para limpar a tela
            public static void limparTela() {
            // Aqui, vamos imprimir 50 quebras de linha para simular a limpeza da tela
            for (int i = 0; i < 50; i++) {
            System.out.println();

        }
    }
}
