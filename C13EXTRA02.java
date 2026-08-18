// Antônio Bonifácio Marques Junior
package Etapa1;
import java.util.Scanner;
public class C13EXTRA02 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double salario, imposto;
        int dependentes;
        System.out.println("Salário: ");
        salario = teclado.nextDouble();
        System.out.println("Número de dependentes: ");
        dependentes = teclado.nextInt();
        imposto = CalcularIRPF(salario, dependentes);
        System.out.println("Imposto = " + imposto);
        teclado.close();
    }
    static double CalcularIRPF(double salario, int dependentes) {
        return C13EXTRA02IRPF.CalcularIRPF(salario, dependentes);
    }
}
