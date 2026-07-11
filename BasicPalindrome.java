package DSA;

import java.util.Scanner;

public class BasicPalindrome {
    static void main() {
        Scanner sc= new Scanner(System.in);
        int n= sc.nextInt();
        int a= n;
        int sum=0;
        while (n >0) {
            int r=n%10;
            sum=sum*10+r;
            n=n/10;
        }
        if(sum==a){
            System.out.println("Palindrome");
        }
        else  {
            System.out.println("Not Palindrome");
        }

    }
}
