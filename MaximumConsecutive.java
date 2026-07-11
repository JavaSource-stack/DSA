package DSA;

import java.util.Arrays;

public class MaximumConsecutive {
    static void main(String[] args) {
        int [] a= {1, 0, 1, 1, 0, 1,1,1,1,1,1,1,1,1,1,1,1,1,1,1,0,1,1,1,1,1,1,1,0,1,1};
        int count=0;
        int j=0;
        int [] b= new int[a.length];
        for(int i=0;i<a.length;i++){
            if(a[i]==1){
                count++;
            }
            else if (a[i]==0) {
            count=0;
            }
            b[j]=count;
            j++;

        }
        System.out.println(Arrays.toString(b));
        System.out.println(count);
    }
}
