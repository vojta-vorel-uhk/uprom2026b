package uprom;

import java.util.ArrayList;

public class Cviko11_Uloha01
{
    public static void main(String[] args)
    {
        ArrayList<String> list1 = new ArrayList<>();
        list1.add("Německo");
        list1.add("Itálie");
        list1.add(1,"Francie");
        list1.add("Portugalsko");
        list1.remove(1);
        System.out.println(list1.get(1));

        // TODO: Prohlédni si třídu Cviko11_List
        Cviko11_List list2 = new Cviko11_List();
        list2.add("Německo");
        list2.add("Itálie");
        list2.insert("Francie",1);
        list2.add("Portugalsko");
        list2.removeAt(1);
        System.out.println(list2.get(1));
    }
}
