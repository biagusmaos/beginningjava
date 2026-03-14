package org.example;

public class ex3 {
    public static void main(String[] args) {
        // Declaração de variaveis
        String aluno = "João";
        int nota1 = 7;
        int nota2 = 8;
        float media = (nota1 + nota2) / 2;

        // Resultados
        System.out.println("Nota da 1ª prova: " + nota1);
        System.out.println("Nota da 2ª prova: " + nota2);

        if (media >= 7) {
            System.out.println(aluno + " você foi aprovado! SUA MÉDIA É: " + media);
        } else if (media >= 5 && media < 7) {
            System.out.println(aluno + " você está em verificação suplementar! SUA MÉDIA É: " + media);
        } else {
            System.out.println(aluno + " você foi reprovado! SUA MÉDIA É: " + media);
        }
    }
}
