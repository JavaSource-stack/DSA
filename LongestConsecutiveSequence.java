package DSA;

import java.util.Arrays;

public class LongestConsecutiveSequence {
    static void main(String[] args) {
        int [] a={1,2,2,3,4,4,5,6,6};
Arrays.sort(a);
        int  maxcount=0;
        int count=1;
        for(int i=0;i<a.length-1;i++){
            if(a[i]==a[i+1]){
                continue;
            }
            int x=a[i];
            if(a[i+1]==x+1){
                count++;
                maxcount=Math.max(maxcount,count);
            }

            else {
                count=1;
            }
        }
        if(maxcount==0){
            maxcount++;
        }
        System.out.println(maxcount);
    }
}
