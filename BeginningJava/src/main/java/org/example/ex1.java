package org.example;

public class ex1 {
    public static void main(String[] args) {
        String nomeDaLoja = "Loja Mamão com Açúcar";
        int valorProduto = 1000;
        int prestacao = (valorProduto/5);

        System.out.println(nomeDaLoja);
        System.out.println("Valor total do seu produto: " + valorProduto);
        System.out.println("Total de parcelas: 5 ");
        System.out.println("O valor da sua parcela é de " +  prestacao + " reais. ");
    }
}
