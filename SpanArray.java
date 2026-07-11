package DSA;

import java.util.Scanner;

public class SpanArray {
    static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the size");
        int n= sc.nextInt();
        System.out.println("Enter the elements:");
        int span=0;
        int [] arr= new  int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        int max=arr[0];
        int min=arr[0];
        for(int i=0;i<n;i++){
            if(arr[i]>max){
                max=arr[i];
            }
            if(arr[i]<min){
                min=arr[i];
            }
        }
        span= max-min;
        System.out.println("The span is "+span);
    }
}
