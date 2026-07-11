package DSA;

import java.util.Arrays;

public class LaderArray {
    static void main(String[] args) {
        int [] a={10, 22, 12, 3, 0, 6};
        // if arrays is already in decreasing order than return whole array
        int end=a.length-1;
        int min=Integer.MIN_VALUE;
        int j=0;
        int [] b= new int[a.length];
        int count =0;
        for(int i=end;i>=0;i--){
            // for inserting
            if(a[i]>min) {
                min = Math.max(min, a[i]);
                b[j]=min;
                j++;
                count++;
            }
        }
        System.out.println(count);
        System.out.println(Arrays.toString(b));
        int l = 0, r =count-1;
        while(l < r){
            int t = b[l];
            b[l] = b[r];
            b[r] = t;
            l++;
            r--;
        }
        System.out.println(Arrays.toString(b));
    }
}
