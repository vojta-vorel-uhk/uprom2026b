package uprom;

public class Cviko11_UlohaT4
{
    public static void main(String[] args)
    {
    }
    public static int ovladlAdamek(int[] a, int[] b, int[] c){
        if(a.length != b.length || a.length != c.length)
            return -1;
        int count=0;
        for(int i=0; i<a.length;i++){
            int celkem = a[i]+b[i]+c[i];
            if( a[i] > celkem/2){
                count++;
            }
        }
        return count;
    }

    // TODO:
    //    Prezidentských voleb se zůčastnili tři kandidáti: Adámek,
    //    Bárta a Cibulka. Říkáme, že kandidát ovládl určitý volební
    //    okrsek, pokud zde získal více než polovinu všech odevzdaných
    //    hlasů. Napište metodu s názvem ovladlAdamek, která na vstupu
    //    má tři pole typu int[]: adamek, barta a cibulka. Každé vstupní
    //     pole obsahuje počty hlasů z jednotlivých okrsků pro daného
    //     kandidáta. Výstup je počet okrsků, které ovládl Adámek.
    //     Pokud nemají vstupní pole shodnou délku, výstup musí být -1.
}
