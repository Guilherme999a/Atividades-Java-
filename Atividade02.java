package br.unipar;

public class Atividade02 {
    public static void main(String[] args) {

        String nomePessoa = "Guilherme";
        int idadePessoa = 23;
        double salarioPessoa = 4500;
        int mesesTrabalhados = 12;
        int produtosComprados = 125;
        double gastosProdutosComprados = 1250;
        double descontoFixoSalario = 1500;
        double salarioAnualLiquido = 36000;

        System.out.println("Salario total anual: " + salarioPessoa * mesesTrabalhados);
        System.out.println("Desconto do salario bruto: " + descontoFixoSalario);
        System.out.println("Salario anual liquido: " + salarioAnualLiquido);
        System.out.println("Media de gasto por produto: " + gastosProdutosComprados/ produtosComprados);
        System.out.println("Nome: " + nomePessoa + ", Salario anual liquido: " + salarioAnualLiquido);


    }
}
