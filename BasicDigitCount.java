package DSA;

import java.util.Scanner;

public class BasicDigitCount {
    static void fastcount(int n){
      n=Math.abs(n);
      int res= (int) Math.log10(n)+1;
        System.out.println("The n countain: "+res+"digits");
    }
    static void main() {
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        fastcount(n);
        int count =0;
         while(n>0){
             n=n/10;
             count++;
         }
        System.out.println("The n contains : "+count+" digits\n");
    }
}
