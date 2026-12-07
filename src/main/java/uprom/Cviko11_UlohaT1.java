package uprom;

import java.util.Arrays;

public class Cviko11_UlohaT1
{
    public static void main(String[] args)
    {
        System.out.println(Arrays.toString(mocniny(10000000)));
    }

    public static int[] mocniny(int n){
        int[] result = new int[n];
        for(int i=0;i<result.length;i++){
            result[i] = (i+1)*(i+1);
        }
        return result;
    }

    // TODO:
    //  Posloupnost druhých mocnin přirozených čísel je: 1,4,9,16,25,36,49,64,81,100,121,... atd.
    //  Napište metodu s názvem mocniny, která (pro vstup N) vrátí pole prvních N členů posloupnosti.

}
