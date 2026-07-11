package DSA;

import java.util.Arrays;

public class RemoveDuplicates {
    static void main(String[] args) {
        int [] a= {4,1,2,1,2};
        Arrays.sort(a);
        int n=a.length;
        int count =0;
        for(int i=0;i<n-1;i++){
            if(a[i]==a[i+1]){
                count++;
            }
        }
        int size=n-count;
        int [] b = new int[size];
        b[0]=a[0];
        int indx=0;
        for(int i=0;i<a.length;i++){

            if(a[i]!=b[indx]){
                indx++;
                b[indx]=a[i];
            }
        }
        System.out.println(Arrays.toString(b));

        // optimized way to  solve this

        int   y=0;
        for(int i=1;i<a.length;i++){
            if(a[i]!=a[y]){
                y++;
                a[y]=a[i];
            }
        }
        for(int i=0;i<=y;i++){
            System.out.println(a[i]);
        }
        System.out.println("The L:"+y);
    }

}