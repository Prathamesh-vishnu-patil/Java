import java.util.*;
public class MultiDimensional{
    public static void main(String args[]){
        ArrayList<ArrayList<Integer>> mainList = new ArrayList<>();
        ArrayList<Integer> list = new ArrayList<>();
        list.add(1); 
        list.add(2);
        mainList.add(list);
        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(3);
        list2.add(4);
        mainList.add(list2);
        ArrayList<Integer> list3 = new ArrayList<>();
        ArrayList<Integer> list4 = new ArrayList<>();
        ArrayList<Integer> list5 = new ArrayList<>();
        for(int i = 1; i<=5; i++){
            list3.add(i);
            list4.add(i*2);
            list5.add(i*3);
        }
        mainList.add(list3);
        mainList.add(list4);
        mainList.add(list5);

        for(int i = 0; i<mainList.size(); i++){
            ArrayList<Integer> currList = mainList.get(i);
            for(int j = 0; j<currList.size(); j++){
                IO.print(currList.get(j) + " ");
            }
            IO.println();
        }
        IO.print(mainList);
    }
}