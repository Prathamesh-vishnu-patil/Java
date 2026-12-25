import java.util.ArrayList;
public class ALMax{
    public static void main(String[] args){
        ArrayList<Integer> list = new ArrayList<>();
        list.add(6);
        list.add(4);
        list.add(9);
        list.add(0);
        list.add(3);
        int max = Integer.MIN_VALUE;
        for(int i = 0; i<list.size(); i++){
            if(list.get(i)>max){
                max = list.get(i);
            }
        }
        IO.print(max);
    }
}