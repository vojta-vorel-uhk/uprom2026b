package uprom;

public class Cviko10_Uloha00
{
    public static void main(String[] args)
    {
        int[] numbers1 = {6,987,57,5};
        int[] numbers2 = {46,19587,1055,0,205};
        // TODO na doma: otestovat
    }

    public static int[] concat(int[] a, int[] b){
        int[] result = new int[ a.length+b.length ];
        for(int i=0;i<a.length;i++){
            result[i] = a[i];
        }
        for(int i=0;i<b.length;i++){
            result[a.length + i] = b[i];
        }
        return result;
    }

    // TODO:
    //  Doplň metodu, která spojí dvě pole do jednoho
}
