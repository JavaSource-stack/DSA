package DSA;

import java.util.Arrays;

public class MajorityElementsInArray {
    static void main(String[] args) {
        int [] a={1, 2, 1, 1, 3, 2, 2};
//        Arrays.sort(a);
        int x=a.length/3;
        int count=1;
        int j=0;
        int [] b=new int[a.length];
        for(int i=0;i<a.length-1;i++){
            if(a[i]==a[i+1]){
                count++;
            }
            else{
                if(count>x ){
                    b[j]=a[i];
                    j++;
                }
                count=1;
            }
        }
        if (count > x) {
            b[j++] = a[a.length- 1];
        }
        // optimized version
        System.out.println(Arrays.toString(b));
    }
}
