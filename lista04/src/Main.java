import Models.*;

import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        abrirAtividade();
        scanner.close();
    }

    public static void abrirAtividade(){
        System.out.println("---------------------------------");
        System.out.println("ATIVIDADES:");
        System.out.println("1 - Atividade 1");
        System.out.println("2 - Atividade 2");
        System.out.println("3 - Atividade 3");
        System.out.println("4 - Atividade 4");
        System.out.println("5 - Atividade 5");
        System.out.print("Escolha uma opção: ");

        int opcao = scanner.nextInt();

        switch(opcao){
            case 1:
                abrirAtv1();
                break;
            case 2:
                abrirAtv2();
                break;
            case 3:
                abrirAtv3();
                break;
            case 4:
                abrirAtv4();
                break;
            case 5:
                abrirAtv5();
                break;
            default:
                System.out.println("Opção inválida");
        }
    }

    public static void abrirAtv1(){
        System.out.print("Digite o ano de nascimento: ");
        int anoNascimento = scanner.nextInt();

        System.out.print("Digite o ano atual: ");
        int anoAtual = scanner.nextInt();

        atividade1 atv1 = new atividade1(anoNascimento, anoAtual);
        atv1.verificarIdade();
    }

    public static void abrirAtv2(){
        System.out.print("Digite a velocidade do veículo: ");
        int velocidade = scanner.nextInt();

        atividade2 atv2 = new atividade2(velocidade);
        atv2.calcularMulta();
    }

    public static void abrirAtv3(){
        System.out.print("Digite a primeira nota: ");
        double nota1 = scanner.nextDouble();

        System.out.print("Digite a segunda nota: ");
        double nota2 = scanner.nextDouble();


        atividade3 atv3 = new atividade3(nota1,nota2);
        atv3.verificarSituacao();
    }

    public static void abrirAtv4(){
        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt();

        atividade4 atv4 = new atividade4(numero);
        atv4.verificarNumero();
    }

    public static void abrirAtv5(){
        System.out.print("Digite o lado 1: ");
        int lado1 = scanner.nextInt();

        System.out.print("Digite o lado 2: ");
        int lado2 = scanner.nextInt();

        System.out.print("Digite o lado 3: ");
        int lado3 = scanner.nextInt();

        atividade5 atv5 = new atividade5(lado1, lado2, lado3);
        atv5.analisarTriangulo();
    }
}