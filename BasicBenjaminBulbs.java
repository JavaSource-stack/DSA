package DSA;

import java.util.Scanner;

public class BasicBenjaminBulbs {
    static void main() {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println("The toggled bulbs are: ");
        for(int i=1;i<=n;i++){
            int a= (int) Math.sqrt(i);
            if(a*a==i){
                System.out.println("The bulb is "+i);
            }
        }
    }
}
