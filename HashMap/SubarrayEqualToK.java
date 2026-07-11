package DSA.HashMap;

import java.util.HashMap;

public class SubarrayEqualToK {
    static void main(String[] args) {
        int [] a= {1,1,1};
        int k=2;
        int [] prefixsum = new int [a.length];
        prefixsum[0]=a[0];
        for(int i=1;i<a.length;i++){
            prefixsum[i] = prefixsum[i-1]+a[i];
        }
        HashMap<Integer,Integer> map = new HashMap<>();
        int count=0;
        for(int i=0;i<prefixsum.length;i++){
            if(prefixsum[i]==k){
                count++;
            }
            int value = prefixsum[i]-k;
            if(map.containsKey(value)){
                count+=map.get(value);
            }
            map.put(prefixsum[i],map.getOrDefault(prefixsum[i],0)+1);
        }
        System.out.println(count);
        System.out.println(map);
    }
}
