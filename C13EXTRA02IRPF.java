// Antônio Bonifácio Marques Junior
package Etapa1;
public class C13EXTRA02IRPF {
    public static double CalcularIRPF(double salario, int dependentes) {
        double baseCalculo, imposto;
        baseCalculo = salario - dependentes * 150;
        if (baseCalculo <= 1000) {
            imposto = 0;
        } else if (baseCalculo <= 5000) {
            imposto = baseCalculo * 0.10;
        } else if (baseCalculo <= 10000) {
            imposto = baseCalculo * 0.15;
        } else {
            imposto = baseCalculo * 0.20;
        }
        return imposto;
    }
}
