package br.unipar;

public class Atividade01 {

    public static void main(String[] args) {

        int idadePessoa = 23;
        int idadePessoa2 = 55;
        int somaIdade = idadePessoa + idadePessoa2;
        double alturaPessoa = 1.65;
        int multiplicacao = 2;
        double idadeMultiplicada =  alturaPessoa * multiplicacao;
        String nomePessoa = "Guilherme ";
        String sobrenomePessoa = "Spillere ";
        boolean estudantePessoa = true;
        String nomeCompleto = nomePessoa + sobrenomePessoa;

        System.out.println("Idade: " + idadePessoa);
        System.out.println("Altura: " + alturaPessoa);
        System.out.println("Pessoa e estudante?: " + estudantePessoa);
        System.out.println("Nome Completo: " + nomeCompleto);
        System.out.println("Soma da idade: " + somaIdade);
        System.out.println("Idade multiplicada: " + idadeMultiplicada);
    }
}
