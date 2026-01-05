import java.util.Locale;
import java.util.Scanner;

public class Atletas {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Qual a quantidade de atletas? ");
        int quantidadeAtletas = sc.nextInt();

        String nome, atletaMaisAlto = "";
        int quantidadeHomens = 0, quantidadeMulheres = 0;
        char sexo;
        double altura = 0.0, maiorAltura = 0.0, peso = 0.0, pesoTotal = 0.0, pesoMedio = 0.0, porcentagemHomens = 0.0, somaAlturaF = 0.0, alturaMediaF = 0.0;
        for (int i = 1; i <= quantidadeAtletas; i++) {
            System.out.println("Digite os dados do atleta número " + i);
            sc.nextLine();
            System.out.print("Nome: ");
            nome = sc.nextLine();
            System.out.print("Sexo: ");
            sexo = sc.next().toUpperCase().charAt(0);
            while (sexo != 'M' && sexo != 'F') {
                System.out.print("Valor Invalido! Favor digitar F ou M: ");
                sexo = sc.next().toUpperCase().charAt(0);
            }
            System.out.print("Altura: ");
            altura = sc.nextDouble();
            while (altura <= 0) {
                System.out.print("Valor Invalido! Favor digitar um valor positivo: ");
                altura = sc.nextDouble();
            }
            System.out.print("Peso: ");
            peso = sc.nextDouble();
            while (peso <= 0) {
                System.out.print("Valor Invalido! Favor digitar um valor positivo: ");
                peso = sc.nextDouble();
            }

            // Vai somar o pesos de todos os atletas, para que no momento de  sair do laço for, seja calculado a media
            pesoTotal += peso;

            // Valida o atleta mais alto
            if (altura > maiorAltura) {
                atletaMaisAlto = nome;
                maiorAltura = altura;
            }

            // Valida sexo e armazena valores nas váriaveis para calculo de porcentagem de homens e altura media feminina
            if (sexo == 'M') {
                quantidadeHomens++;
            } else {
                quantidadeMulheres++;
                somaAlturaF += altura;
            }

        }

        // Calculo do peso médio do atletas
        pesoMedio = (double) pesoTotal / quantidadeAtletas;
        // Porcentagem de Homens
        porcentagemHomens = (double) quantidadeHomens / quantidadeAtletas * 100;
        // Altura média Feminina
        alturaMediaF = (double) somaAlturaF / quantidadeMulheres;

        System.out.println();
        System.out.println("Relatório:");
        System.out.println();
        System.out.printf("Peso médio dos atletas: %.2f%n", pesoMedio);
        System.out.printf("Atlete mais alto: %s%n", atletaMaisAlto);
        System.out.printf("Porcentagem de homens: %.1f%%%n", porcentagemHomens);
        if (alturaMediaF > 0.0) {
            System.out.printf("Altura média das Mulheres: %.2f", alturaMediaF);
        } else {
            System.out.println("Não há Mulheres Cadastradas");
        }

        sc.close();
    }
}
