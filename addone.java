import java.util.Scanner;
import java.util.ArrayList;
import java.util.Collections;
public class addone
{
    public static ArrayList<Integer> function(int[] arr)
    {
        ArrayList<Integer> result = new ArrayList<>();
        int n = arr.length;
        int carry = 1;
        for(int i=n-1;i>=0;i--)
        {
            if(arr[i]+carry <=9)
            {
                result.add(arr[i]+carry);
                carry = 0;
            }
            else{
                result.add(0);
                carry=1;
            }
        }
        if(carry==1)
        {
            result.add(1);
        }
        Collections.reverse(result);
        return result;
    }

    public static void main(String args[])
    {
        Scanner input = new Scanner(System.in);

        int n = input.nextInt();
        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        System.out.println(function(arr));
    }
}
