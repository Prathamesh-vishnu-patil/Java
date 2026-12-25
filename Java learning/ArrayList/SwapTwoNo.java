import java.util.*;
public class SwapTwoNo{
    public static void main(String args[]){
        Scanner sc =  new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();
        IO.print("Enter the size");
        int n = sc.nextInt();
        IO.print("Enter the elements");
        for(int i = 0; i<n; i++){
            list.add(sc.nextInt());
        }
        IO.print("Enter the two indices to swap");
        int idx1 = sc.nextInt();
        int idx2 = sc.nextInt();

        int temp = list.get(idx1);
        list.set(idx1, list.get(idx2));
        list.set(idx2, temp);
        IO.print("After swapping : ");
        for(int i = 0; i<list.size(); i++){
            IO.print(list.get(i) + " ");
        }
    }
}