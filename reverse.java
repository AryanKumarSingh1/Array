import java.util.Scanner;
import java.util.ArrayList;
public class reverse {
    public static void main(String args[])
    {
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> arr = new ArrayList<>();
        int n = input.nextInt();
        for(int i =0;i<n;i++)
        {
            int element = input.nextInt();
            arr.add(element);
        }
        int i=0;
        int j = arr.size()-1;
        while(i<j)
        {
            int temp = arr.get(i);
            arr.set(i,arr.get(j));
            arr.set(j,temp);
            i++;
            j--;
        }
        System.out.println(arr);
    }
}
