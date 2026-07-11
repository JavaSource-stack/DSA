package DSA;

import java.util.Arrays;
import java.util.Scanner;

public class LeftRotation {
    static void main(String[] args) {
        int [] a={1,2,3,4,5,6,7};
        Scanner sc= new Scanner(System.in);
        int k=sc.nextInt();
        int end =a.length-1;
        if(k>0){
        if(k>a.length){
           k=k%a.length;
        }
        for(int i=0;i<k;i++){
            for(int j=0;j<end;j++){
                int temp=a[j];
                a[j]=a[j+1];
                a[j+1] =temp;
            }
        }
            System.out.println(Arrays.toString(a));
        }
        else{
            if(k==0){
                System.out.println(Arrays.toString(a));
            }
        }
    }
}
