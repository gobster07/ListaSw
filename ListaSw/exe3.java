
/**
 * Escreva uma descrição da classe exe3 aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
import java.util.Scanner;
public class exe3
{
        public static void main(String args[]){
        Scanner in = new Scanner(System.in);
        int n1, n2, n3, op;
        int max, mid, min;
        System.out.println('\u000C');

        System.out.println("Qual o valor 1?");
        n1 = in.nextInt();
        System.out.println("Qual o valor 2?");
        n2 = in.nextInt();
        System.out.println("Qual o valor 3?");
        n3 = in.nextInt();
        System.out.println("Qual a opção?");
        op = in.nextInt();

        switch(op){
            case 2:
            max = Math.max(n1, n2);
            max = Math.max(max, n3);
            min = Math.min(n1,n2);
            min = Math.min(min,n3);
            if (max == n1 && min == n2) {
                System.out.println(n1 + "," + n3 + "," + n2);
            } else if (max == n2 && min == n1) {
                System.out.println(n2 + "," + n3 + "," + n1);
            } else if (max == n1 && min == n3) {
                System.out.println(n1 +  "," + n2 + "," + n3);
            } else if (max == n2 && min == n3) {
                System.out.println(n2 + "," + n1 + "," + n3);
            } else if (max == n3 && min == n2) {
                System.out.println(n3 + "," + n1 + "," + n2);
            } else if (max == n3 && min == n1) {
                System.out.println(n3 +"," + n2 + "," + n1);
            }
            break;
            
            case 1:
            max = Math.max(n1, n2);
            max = Math.max(max, n3);
            min = Math.min(n1,n2);
            min = Math.min(min,n3);
            if (max == n2 && min == n1) {
                System.out.println(n1 + "," + n3 + "," + n2);
            } else if (max == n1 && min == n2) {
                System.out.println(n2 + "," + n3 + "," + n1);
            } else if (max == n3 && min == n1) {
                System.out.println(n1 +  "," + n2 + "," + n3);
            } else if (max == n3 && min == n2) {
                System.out.println(n2 + "," + n1 + "," + n3);
            } else if (max == n2 && min == n3) {
                System.out.println(n3 + "," + n1 + "," + n2);
            } else if (max == n1 && min == n3) {
                System.out.println(n3 +"," + n2 + "," + n1);
            }
            break;
            
            case 3:
            max = Math.max(n1, n2);
            max = Math.max(max, n3);
            min = Math.min(n1,n2);
            min = Math.min(min,n3);
            if (max == n3) {
                System.out.println(n1 + "," + n3 + "," + n2);
            
            } else if (max == n2) {
                System.out.println(n1 +  "," + n2 + "," + n3);
            } else if (max == n1) {
                System.out.println(n2 + "," + n1 + "," + n3);
            }
            break;
        }
    }
    }