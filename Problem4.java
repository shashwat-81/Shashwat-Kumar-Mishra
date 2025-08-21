import java.util.*;

public class Problem4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        // size of array
        System.out.println("Enter the size of the array: ");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the array elements:");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        // create a map to store the results
        Map<Integer,Integer> result=new HashMap<>();
        for(int i=1;i<10;i++){
           int count = 0;
            for (int num:arr) {
                if (num%i == 0) {
                    count++;
                }
            }
             result.put(i,count);
        }
        System.out.println(result);
    }
}