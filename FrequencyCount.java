package DSA;

import java.util.Arrays;

public class FrequencyCount {
    static void main(String[] args) {
        int [] a={2,1,2,1,2,1,3,1,1,1,2,3,4};
        int v=-1;
        int [] freq = new int[a.length];
        for(int i=0;i<a.length;i++){
            int count=1;
            if(freq[i]==v)continue;
            for(int j=i+1;j<a.length;j++){
                if(a[j]==a[i]){
                    count++;
                    freq[j]=v;
                }
            }
            freq[i]=count;
        }
        System.out.println(Arrays.toString(freq));
        int c=0;
        for(int i=0;i<freq.length;i++){
            if(freq[i]==1){
                c=i;
            }
        }
        System.out.println(a[c]);
    }
}
