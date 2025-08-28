package Aplicação;

import Arvores.ABBint;
import java.util.Scanner;

public class MenuABB {
    public static void main(String[] args) {
        Scanner le = new Scanner(System.in);
        //ABBint abb = new ABBint();
        int opcao;
        do{
            System.out.println("0 - Sair");
            System.out.println("1 - Inserir valor na ABB");
            System.out.println("2 - Apresenta ABB (em ordem)");
            System.out.print("Opção: ");
            opcao= le.nextInt();
            switch (opcao){
                case 0:
                    System.out.println("Fechando a execução");
                    break;
                case 1:
                    System.out.println("Valor a ser inserido: ");
                    int valor = le.nextInt();
                    abb.root = abb.inserir(abb.root, valor);
                    break;
                case 2:
                    System.out.println("\t Apresentação: ");
                    abb.show();
                    break;
                default:
                    System.out.println("Opção inválida");
            }
        }while (opcao != 0);
        le.close();
    }
}
