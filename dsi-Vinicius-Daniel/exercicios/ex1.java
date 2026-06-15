package exercicios;

import java.util.Scanner;

public class ex1 {
     public static void main(String[] args){ 

    Scanner dados = new Scanner(System.in);
    String nomeusuario;
    
    
    System.out.println("ID do funcionario:");
    int idfuncionario = dados.nextInt();

    System.out.println("Me diga seu nome:"); 
    nomeusuario = dados.nextLine();   

    System.out.println("Me diga a quantidade de horas que você trabalhou:");
    int horastrabalhadas = dados.nextInt();

    System.out.println("Qual o valor que você recebe hora ($):");
    double valorhoras = dados.nextDouble();

    System.out.println("Idade do funcionário");
    int idadefuncionario = dados.nextInt();

    System.out.println("Numero de filhos menores de 14 anos:");
    int filhos14 = dados.nextInt();

    System.out.println("Tempo de Serviço (anos)");
    int temposervico = dados.nextInt();

    System.out.println("Valor do salario da família");
    double salariofamília = dados.nextDouble();



       
    
        double salarioBruto = horastrabalhadas * valorhoras;

        double inss = salarioBruto * 0.085;

        double salarioFamilia = 150.00;

    
        double impostoderenda;
        if (salarioBruto > 1500) {
            impostoderenda = salarioBruto * 0.15;
        } else if (salarioBruto >= 500) {
            impostoderenda = salarioBruto * 0.08;
        } else {
            impostoderenda = 0;
        }

       
        double adicional = 0;
        if (idadefuncionario > 40) {
            adicional += salarioBruto * 0.035;
        }
        if (temposervico > 15) {
            adicional += salarioBruto * 0.035;
        }

        
        double totalDescontos = inss + impostoderenda;
        double salarioLiquido = salarioBruto - totalDescontos + adicional + salarioFamilia;

        System.out.println("\n============ CONTRA-CHEQUE ============");
        System.out.println("Funcionário Nº : " + idfuncionario);
        System.out.println("Nome           : " + nomeusuario);
        System.out.printf("Salário Bruto  : R$ %.2f%n", salarioBruto);
        System.out.printf("INSS (8,5%%)    : R$ %.2f%n", inss);
        System.out.printf("IR             : R$ %.2f%n", impostoderenda);
        System.out.printf("Salário Família: R$ %.2f%n", salarioFamilia);
        System.out.printf("Adicional      : R$ %.2f%n", adicional);
        System.out.printf("Total Descontos: R$ %.2f%n", totalDescontos);
        System.out.printf("Salário Líquido: R$ %.2f%n", salarioLiquido);
        System.out.println("=======================================");
        
        dados.close();
    }
}

     


