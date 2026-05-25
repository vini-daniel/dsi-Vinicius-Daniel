package exercicios;

import java.util.Scanner;

public class ex1 {
     public static void main(String[] args){ 

    Scanner dados = new Scanner(System.in);
    String nomeusuario;
    
    
    System.out.println("Me diga seu nome:"); 
    nomeusuario = dados.nextLine();   

    System.out.println("Me diga a quantidade de horas que você trabalhou:");
    int horastrabalhadas = dados.nextInt();

    System.out.println("Qual o valor que você recebe hora ($):");
    double valorhoras = dados.nextDouble();

    System.out.println("Idade do funcionário");
    int idadefucionario = dados.nextInt();

    System.out.println("Numero de filhos menores de 14 anos:");
    int filhos14 = dados.nextInt();

    System.out.println("Tempo de Serviço (anos)");
    int temposerviço = dados.nextInt();

    System.out.println("Valor do salario da família");
    double salariofamília = dados.nextDouble();



       
    System.out.println("O nome do cliente é: " + nomeusuario);  
    System.out.println("Horas trabalhadas:"+ horastrabalhadas);

     }
}

