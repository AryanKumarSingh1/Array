import java.util.ArrayList;
import java.util.Collections;
public class add {
    public static void main(String [] args)
    {
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(1);
        arr.add(2);
        arr.add(3);
        arr.add(4);
        arr.add(5);
        arr.add(6);
        System.out.println(arr.get(2));
        arr.set(5,6);
        System.out.println(arr.get(5));
        System.out.println(arr);
        int n = arr.size();
        for(int i =0;i<n;i++)
        {
            System.out.println(arr.get(i)+" ");
        }
        arr.add(0,0);
        System.out.println(arr);
        arr.remove(0);
        System.out.println(arr);
        Collections.reverse(arr);
        System.out.println(arr);
    }
}
