package uprom;

public class Cviko11_UlohaT2
{
    public static void main(String[] args)
    {
    }

    public static int pocetVyher(
            float[] mojeSkore,
            float[] ciziSkore,
            float minRozdil)
    {
        if(mojeSkore.length != ciziSkore.length)
            return -1;
        int count = 0;
        for(int i=0; i<mojeSkore.length; i++){
            if( mojeSkore[i] - ciziSkore[i] >= minRozdil){
                count++;
            }
        }
        return count;
    }
    // TODO:
    //  Napište metodu s názvem pocetVyher, která na vstupu má dvě pole
    //  mojeSkore a ciziSkore typu float[] a číslo minRozdil typu float.
    //  Výstup je počet pozic, na kterých má pole mojeSkore alespoň
    //  o minRozdil vyšší hodnotu než pole ciziSkore.
    //  Pokud mají vstupní pole rozdílnou délku, výstup musí být -1.

}
