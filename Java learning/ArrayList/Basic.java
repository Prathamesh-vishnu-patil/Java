import java.util.ArrayList;
public class Basic{
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();
        ArrayList<String> list2 = new ArrayList<>();
        ArrayList<Boolean> list3 = new ArrayList<>();

        list.add(1); //O(1)
        list.add(2);
        list.add(3);
        list.add(1,45); //O(n)
        IO.println(list);

        //Get Operation - O(1);
        // int element = list.get(2);
        // IO.println(element);

        //Delete
        // list.remove(2);
        // IO.println(list);

        //Set
        // list.set(2,98);
        // IO.println(list);

        //Contains
        // IO.println(list.contains(98));
        // IO.println(list.contains(100));
        // IO.println(list.contains(3));
    }
}