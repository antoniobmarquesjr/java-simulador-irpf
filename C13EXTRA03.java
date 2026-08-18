// Antônio Bonifácio Marques Junior
package Etapa1;
import java.util.Scanner;
import java.util.ArrayList;
public class C13EXTRA03 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ArrayList<String> NOMES = new ArrayList<String>();
        ArrayList<Double> IMPOSTOS = new ArrayList<Double>();
        String nome, auxNome;
        double salario, imposto, auxImposto;
        int dependentes;
        System.out.println("Nome do funcionário ou X para sair: ");
        nome = teclado.nextLine();
        while (!nome.equalsIgnoreCase("X")) {
            System.out.println("Salário: ");
            salario = teclado.nextDouble();
            System.out.println("Número de dependentes: ");
            dependentes = teclado.nextInt();
            teclado.nextLine();
            imposto = C13EXTRA02IRPF.CalcularIRPF(salario, dependentes);
            NOMES.add(nome);
            IMPOSTOS.add(imposto);
            System.out.println("Nome do funcionário ou X para sair: ");
            nome = teclado.nextLine();
        }
        for (int rep = 0; rep < NOMES.size() - 1; rep++) {
            for (int aux = 0; aux < NOMES.size() - 1 - rep; aux++) {
                if (NOMES.get(aux).compareToIgnoreCase(NOMES.get(aux + 1)) > 0) {
                    auxNome = NOMES.get(aux);
                    NOMES.set(aux, NOMES.get(aux + 1));
                    NOMES.set(aux + 1, auxNome);
                    auxImposto = IMPOSTOS.get(aux);
                    IMPOSTOS.set(aux, IMPOSTOS.get(aux + 1));
                    IMPOSTOS.set(aux + 1, auxImposto);
                }
            }
        }
        for (int rep = 0; rep < NOMES.size(); rep++) {
            System.out.println(NOMES.get(rep) + " - " + IMPOSTOS.get(rep));
        }
        teclado.close();
    }
}
