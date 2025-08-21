import java.util.*;
public class Problem3 {
    public static void main(String[] args){

        Scanner sc =new Scanner(System.in);

        // user input
        System.out.println("Enter a number X: ");
        int x=sc.nextInt();

        if(x%2==0)
        x=x-1;
        else x=x;

        //generate output
        for(int i=1;i<=x;i++){
            System.out.print((2 * i - 1));
            if (i < x) {
                System.out.print(", ");
            }
        }

    }
    
}
