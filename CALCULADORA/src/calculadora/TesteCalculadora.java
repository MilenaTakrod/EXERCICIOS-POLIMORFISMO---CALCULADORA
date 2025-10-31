package calculadora;

import java.util.Scanner;

public class TesteCalculadora {
    public static void executar() {
                     Scanner scanner = new Scanner(System.in);
        Calculadora calc = new Calculadora();
        
        System.out.println("\n=== CALCULADORA - SOBRECARGA DE MÉTODOS ===");
        
        int opcao;
        do {
            System.out.println("\nEscolha o tipo de soma:");
            System.out.println("1 - Dois números inteiros");
            System.out.println("2 - Três números inteiros");
            System.out.println("3 - Dois números decimais");
            System.out.println("0 - Voltar ao menu principal");
            System.out.print("Opção: ");
            
            opcao = scanner.nextInt();
            
            switch (opcao) {
                case 1:
                    System.out.print("Digite o primeiro número inteiro: ");
                    int num1 = scanner.nextInt();
                    System.out.print("Digite o segundo número inteiro: ");
                    int num2 = scanner.nextInt();
                    calc.somar(num1, num2);
                    break;
                    
                case 2:
                    System.out.print("Digite o primeiro número inteiro: ");
                    int a = scanner.nextInt();
                    System.out.print("Digite o segundo número inteiro: ");
                    int b = scanner.nextInt();
                    System.out.print("Digite o terceiro número inteiro: ");
                    int c = scanner.nextInt();
                    calc.somar(a, b, c);
                    break;
                    
                case 3:
                    System.out.print("Digite o primeiro número decimal: ");
                    double d1 = scanner.nextDouble();
                    System.out.print("Digite o segundo número decimal: ");
                    double d2 = scanner.nextDouble();
                    calc.somar(d1, d2);
                    break;
                    
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                    
                default:
                    System.out.println("Opção inválida!");
            }
            
        } while (opcao != 0);
    }
}
