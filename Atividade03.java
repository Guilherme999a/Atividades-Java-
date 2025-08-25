package br.unipar;

import java.text.DecimalFormat;

public class Atividade03 {
    public static void main(String[] args) {

        String nomeProduto = "Creatina";
        double valorProduto = 99.00;
        int quantidadeProdutoComprados = 10;
        double impostoProdutoComprado = 10.00;
        double margemDeLucro = 15.00;
        double valorImpostoProduto = valorProduto  * (impostoProdutoComprado / 100);
        double valorPeodutIposto = valorProduto  + valorImpostoProduto;
        double valorMargemLucro = valorProduto * margemDeLucro;
        double valorProdutoDecimal = ((valorProduto * 100) / 100);
        DecimalFormat df = new DecimalFormat("#.00");
        String valorProdutoFormatado = df.format(valorProdutoDecimal);


        System.out.println("Precos para duas casas decimais: " + valorProdutoFormatado);
        System.out.println("Valor total gasto R$: " + valorProduto * quantidadeProdutoComprados);
        System.out.println("Valor gasto com impostos R$: " + valorImpostoProduto);
        System.out.println("Margem de lucro por produto R$: " + valorMargemLucro);
        System.out.println("Valor produto arredondado para duas casas decimal R$: " + valorProduto);
    }
}
