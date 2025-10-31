package calculadora;

public class Calculadora {
	public int somar(int a, int b) {
        int resultado = a + b;
        System.out.println("Soma de inteiros: " + a + " + " + b + " = " + resultado);
        return resultado;
    }
    public int somar(int a, int b, int c) {
        int resultado = a + b + c;
        System.out.println("Soma de três inteiros: " + a + " + " + b + " + " + c + " = " + resultado);
        return resultado;
    }
    public double somar(double a, double b) {
        double resultado = a + b;
        System.out.println("Soma de decimais: " + a + " + " + b + " = " + resultado);
        return resultado;
    }
}
