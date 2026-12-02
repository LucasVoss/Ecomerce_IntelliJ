package View;

import java.util.Scanner;

public class ConsoleView {

    private static Scanner teclado = new Scanner(System.in);

    public void titulo(String texto){
        System.out.println();
        System.out.println("--------------" + texto + "------------------");
    }


    public void mensagem(String texto){
        System.out.println(texto);
    }

    public void erro(String texto){
        System.out.println("[ERRO]" + texto);
    }

    public String lerTexto(String pergunta){
        System.out.println(pergunta);
        return teclado.nextLine(). trim();
    }

    public int lerNumero(String pergunta){
        String texto = lerTexto(pergunta);
        try{
            return Integer.parseInt(texto);
        }catch (NumberFormatException e){
            return -1;
        }
    }

    public  String dinheiro(double valor){
        return String.format("R$ %.2f", valor);
    }


}
