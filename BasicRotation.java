package DSA;

import java.util.Scanner;

public class BasicRotation {
    static void main() {
        Scanner sc=  new Scanner(System.in);
        int n=sc.nextInt();
        int k=sc.nextInt();
        int res= (int) Math.log10(n)+1;
        int count=res-1;
        int result=0;
        if (k>0) {
            if (k > res) {
                k = k % res;
            }
            for (int i = 0; i < k; i++) {
                int r = n % 10;
                n = n / 10;
                result = (((int) Math.pow(10, count)) * r) + n;   //
                n = result;
            }
        }
        else{
            k=Math.abs(k);
            if (k > res) {
                k = k % res;
            }
            for (int i=0;i<k;i++){
                int a=(int)Math.pow(10,count);
             int r=n/a;
             n=n%a;
             result= (n*10)+r;
             n=result;
            }
        }
            if(k==0){
                result=n;
            }
        System.out.println("After rotation: "+result);
    }
}