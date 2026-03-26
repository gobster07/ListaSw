
/**
 * Escreva uma descrição da classe exe2 aqui.
 * 
 * @author (seu nome) 
 * @version (um número da versão ou uma data)
 */
import java.util.Scanner;
public class exe2
{
    public static void main (String args[]){
        Scanner in = new Scanner(System.in);

        System.out.println('\u000C');

        int valor, unidade, dezena, centena, dec, milhar;
        String resultado = "";

        System.out.println("Qual o valor em R$?");
        valor = in.nextInt();

        milhar = valor / 1000;

        centena = (valor - milhar*1000) / 100 ;

        dec = valor - (centena * 100) - (milhar * 1000);

        dezena = (valor - (centena * 100) - (milhar * 1000)) / 10;

        unidade = (valor - (centena * 100) - (milhar * 1000) - (dezena*10));

        if(valor <= 9999 && valor >= 1){
            if(milhar != 0){
                switch(milhar){
                    case 1:
                        resultado += "mil ";
                        break;
                    case 2:
                        resultado += "dois mil ";
                        break;
                    case 3:
                        resultado += "tres mil ";
                        break;
                    case 4:
                        resultado += "quato mil ";
                        break;
                    case 5:
                        resultado += "cinco mil ";
                        break;
                    case 6:
                        resultado += "seis mil ";
                        break;
                    case 7:
                        resultado += "sete mil ";
                        break;
                    case 8:
                        resultado += "oito mil ";
                        break;
                    case 9:
                        resultado += "nove mil ";
                        break;
                    default:
                }
            } else{
                resultado += "";
            }
            if(centena != 0){
                if(dec == 0){
                    resultado += "e ";
                }
                switch(centena){
                    case 1:
                        if(dec != 0){
                            resultado += "cento ";
                        } else if (milhar != 0){
                            resultado += "cem ";
                        }else {
                            resultado += "cem ";
                        }
                        break;
                    case 2:
                        resultado += " duzentos ";
                        break;
                    case 3:
                        resultado += " trezentos ";
                        break;
                    case 4:
                        resultado += " quatrcentos ";
                        break;
                    case 5:
                        resultado += " quinhentos ";
                        break;
                    case 6:
                        resultado += " seiscentos ";
                        break;
                    case 7:
                        resultado += " setecentos ";
                        break;
                    case 8:
                        resultado += " oitocentos ";
                        break;
                    case 9:
                        resultado += " novecentos ";
                        break;
                }
            } else{
                resultado += " ";
            }
            if(dezena != 0 ){
                if(milhar != 0|| centena != 0){
                    resultado += "e ";
                } else {
                    resultado += " ";
                }
                switch (dezena){
                    case 1:
                        switch(dec){
                            case 10:
                                resultado += "dez ";
                                break;
                            case 11:
                                resultado += "onze ";
                                break;
                            case 12:
                                resultado += "doze ";
                                break;
                            case 13:
                                resultado += "treze ";
                                break;
                            case 14:
                                resultado += "quatorze ";
                                break;
                            case 15:
                                resultado += "quinze ";
                                break;
                            case 16:
                                resultado += "dizesseis ";
                                break;
                            case 17:
                                resultado += "dizessete ";
                                break;
                            case 18:
                                resultado += "dezoito ";
                                break;
                            case 19:
                                resultado += "dezenove ";
                                break;
                        }
                        break;
                    case 2:
                        resultado += "vinte ";
                        break;
                    case 3:
                        resultado += "trinta ";
                        break;
                    case 4:
                        resultado += "quarenta ";
                        break;
                    case 5:
                        resultado += "cinquenta ";
                        break;
                    case 6:
                        resultado += "sessenta ";
                        break;
                    case 7:
                        resultado += "setenta ";
                        break;
                    case 8:
                        resultado += "oitenta ";
                        break;
                    case 9:
                        resultado += "noventa ";
                        break;
                }
            }
            if(unidade != 0 && dezena != 1){
                if(milhar != 0 || centena != 0 || dezena != 0){
                    resultado += "e ";
                }
                switch(unidade){
                    case 1:
                        resultado += "um ";
                        break;
                    case 2:
                        resultado += "dois ";
                        break;
                    case 3:
                        resultado += "tres ";
                        break;
                    case 4:
                        resultado += "quatro ";
                        break;
                    case 5:
                        resultado += "cinco ";
                        break;
                    case 6:
                        resultado += "seis ";
                        break;
                    case 7:
                        resultado += "sete ";
                        break;
                    case 8:
                        resultado += "oito ";
                        break;
                    case 9:
                        resultado += "nove ";
                        break;
                }
            }else {
                resultado += " ";
            }
        }else{
            System.out.println("Valor invalido");
        }
        resultado += "reais";
        System.out.println(resultado);
    }
}