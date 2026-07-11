package DSA;

import java.util.Scanner;

public class BasicGcd {
    static void main() {
        Scanner sc= new Scanner(System.in);
        int n1=sc.nextInt();
        int n2= sc.nextInt();
        int smallest=0;
        int result=0;
        int r=0;
        if(n1<n2)
        {
            smallest =n1;
        }
        else{
            smallest=n2;
        }
        for(int i=1;i<=smallest;i++){
            if(n1%i==0 && n2%i==0) {
                result = i;
            }
        }
        //   optimized code
        while(n2!=0){
            r=n1%n2;
            if(r==0) {
                r = n2;
                break;
            }
            n1=n2;
            n2=r;
        }

        System.out.println("The GCD of "+n1+"and"+n2+"is"+result);
        System.out.println(r);
    }
}
