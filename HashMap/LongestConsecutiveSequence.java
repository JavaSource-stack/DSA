package DSA.HashMap;

import java.util.Arrays;
import java.util.HashSet;

public class LongestConsecutiveSequence {
    static void main(String[] args) {
        int [] a={-7,2,-3,8,9,0,8,4,-5,8,-5,-5,1,6,4};
        Arrays.sort(a);
        HashSet<Integer> set = new HashSet<>();
        int count =1;
        int maxcount=0;
        for(int i:a){
            if(set.contains(i)){
                continue;
            }
            else if(set.contains(i-1)){
                count++;
                maxcount=Math.max(maxcount,count);
            }
            else{
                count=1;
            }
            set.add(i);
        }
        System.out.println(maxcount);
        System.out.println(set);
    }
}
