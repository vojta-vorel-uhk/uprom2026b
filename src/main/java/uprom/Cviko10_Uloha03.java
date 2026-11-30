package uprom;

import java.util.Scanner;

public class Cviko10_Uloha03
{
    public static void main(String[] args)
    {
        String[] texts = new String[1_000_000];
        Cviko10_Utils.fillExample(texts);
        Scanner scanner = new Scanner(System.in);
        String s = scanner.nextLine();
        add(texts,s);
        // TODO 2:
        //  Doplň kód, který naplní pole pomocí fillExample,
        //  přečte string z konzole a uloží ho do kolekce pomocí metody add
        // TODO v dalších úlohách:
        //  budeme pracovat s tímto typem "kolekce" - pole s omezenou kapacitou, které nemusí být celé naplněné
    }

    // TODO 1:
    //  Doplň metodu "add", která uloží daný string
    //  na vhodnou pozici v poli texts
    public static void add(String[] texts, String text){
        for(int i=0; i<texts.length; i++){
            if(texts[i] == null){
                texts[i] = text;
                return;
            }
        }
    }
}
