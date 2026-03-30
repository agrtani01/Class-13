import java.util.*; 
import java.io.*; 

public class Recurssen{
    public static void main(String[] args){
        Scanner s = new Scanner(System.in); 

        System.out.println("Enter a number"); 
        int n = s.nextInt(); 

        numbers(n);
    }


    public static void numbers(int n){
        if (n < 1){
            return;
        }

        System.out.println(n);

        numbers(n-1);

    }
}