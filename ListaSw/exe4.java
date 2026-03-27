
/**
 * Escreva uma descrição da classe exe4 aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
import java.util.Scanner;
public class exe4
{
    public static void main(String args[]){
        Scanner in = new Scanner(System.in);
        int op;
        double saldo, valor, limite;
        System.out.println('\u000C');
        
        System.out.println("Digite seu saldo");
        saldo = in.nextDouble();
        System.out.println("Digite uma opção");
        System.out.println("1 - Sacar");
        System.out.println("2 - Depositar");
        System.out.println("3 - Verificar Limite");
        op = in.nextInt();
        
        if(saldo >= 1000){
            limite = saldo * 0.15;
        } else if(saldo >= 500 && saldo < 100){
            limite = saldo * 0.08;
        } else {
            limite = saldo;
        }
        
        switch(op){
            case 1:
                System.out.println("Digite o valor a ser sacado");
                valor = in.nextDouble();
                if (valor > limite){
                    System.out.println("Saque excede o limite");
                } else{
                    System.out.println("Saque no valor de R$" + valor + " liberado");
                }
                break;
            case 2:
                System.out.println("Valor a ser depositado :");
                valor = in.nextDouble();
                saldo = saldo + valor;
                System.out.println("Novo Saldo : R$" + saldo);
                break;
            case 3:
                System.out.println("Limite : %.2f R$" + limite);
        }
    }
}
