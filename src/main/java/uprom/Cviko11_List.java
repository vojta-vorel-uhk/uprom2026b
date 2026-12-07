package uprom;

public class Cviko11_List
{
    private String[] texts = new String[1_000_000];
    private int count = 0;

    // OOP verze metody add z Cviko10_Uloha03
    public void add(String text){
        texts[count] = text;
        count++;
    }

    // OOP verze metody count z Cviko10_Uloha04
    public int count(){
        return count;
    }

    // OOP verze metody insert z Cviko10_Uloha05
    public void insert(
            String text,
            int index)
    {
        if(index < 0 || index > count)
            return;
        for(int i=count-1; i>=index; i--){
            texts[i+1] = texts[i];
        }
        texts[index] = text;
        count++;
    }

    // OOP verze metody removeAt z Cviko10_Uloha06
    public void removeAt(int index) {
        if(index < 0 || index >= count)
            return;
        for(int i=index; i<count-1; i++){
            texts[i] = texts[i+1];
        }
        texts[count-1] = null;
        count--;
    }

    // Metoda get je přístupná zvenku, zatímco pole texts je soukromé (encapsulation)
    public String get(int i) {
        return texts[i];
    }
}
