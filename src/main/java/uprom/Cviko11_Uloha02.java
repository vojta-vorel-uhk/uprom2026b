package uprom;

import java.io.FileNotFoundException;

public class Cviko11_Uloha02
{
    public static void main(String[] args) throws FileNotFoundException
    {
        // TODO (opakování):
        //  Doplň kód, který:
        //   - založí dvě pole typu int[], každé o délce 5
        //   - použije tato pole jako vstup do metody concat (ze třídy Cviko10_Uloha00)
        //     a vypíše délku pole, které se vrátilo jako výstup
        int[] a = new int[5];
        int[] b = {45,55,65,75,85};
        int[] c = Cviko10_Uloha00.concat(a,b);
        System.out.println( c.length );
    }
}
