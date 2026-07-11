package DSA;

import java.util.ArrayList;

public class LongestSubarrays {
    static void main(String[] args) {
        int [] a= {10,5,2,7,1,9};
        // 10, 10 5 ,10 5 2
        int num=15;
        int maxlength=0;
        for(int i=0;i<a.length;i++){ // i=1
            for(int j=i;j<a.length;j++){
                int sum=0;
//                System.out.print("["); // j=1to 5
                for(int k=i;k<=j;k++){
                    // k 1to1
                     sum+=a[k];
//                    System.out.print(a[k]);
//                    if(k < j) System.out.print(", ");
                }
//                System.out.println("]");
                if(sum==num){
                    maxlength=Math.max(maxlength,j-i+1);
                }
            }
        }
        // here we  go optimized  way

        // +ve only
        int end=a.length;
        int i=0;
        int j=0;
        int sum=0;
        int m=0;
        int count =0;
        ArrayList< Integer> list =new ArrayList<>();
        while(j<end){

            sum+=a[j];
            if(sum<num)// condition check
            {
              j++;
            }
            else if(sum==num){
                m=Math.max(m,j-i+1);
                int mi=Math.min(m,j-i+1);
                for(int t=i;t<=j;t++){
                    System.out.println(a[t]);
                }
                count++;
                j++;
            }
            else if(sum>num){
                while(sum>num){
                    sum-=a[i];
                    i++;
                }
                j++;
            }

        }

//        System.out.println(maxlength);
        System.out.println(list);
        System.out.println(m);
    }
}
