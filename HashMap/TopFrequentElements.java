package DSA.HashMap;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class TopFrequentElements {
    static void main(String[] args) {
        int [] nums={1,1,1,1};
        HashMap<Integer,Integer> map = new HashMap<>();
        int k=1;
        int max=0;
        for(int i=0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        int sum=0;
        for(int i: map.values()){
            int n= i;
            if(n>1){
                sum+=(n*(n-1))/n;
            }
            else{
                sum+=n;
            }
        }

        System.out.println(sum);
        System.out.println(map);
        ArrayList<Integer> list = new ArrayList<>();
        for(int i: map.values()){
            list.add(i);
        }
        Collections.sort(list);
        System.out.println(list.size());
        System.out.println(list.get(0));
        int l=list.size()-k;
        ArrayList<Integer> list1 = new ArrayList<>();

        for( int i= list.size()-1;i>=l;i--){
           if(map.containsValue(list.get(i))){
               for(int key : map.keySet()){
                   if(map.get(key) == list.get(i)){
                       if(!list1.contains(key)){   // 👈 bas ye add kar
                           list1.add(key);
                       }
                   }
               }
           }
        }

        System.out.println(list1);
        System.out.println(list);
    }
}
