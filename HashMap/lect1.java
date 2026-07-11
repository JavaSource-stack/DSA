package DSA.HashMap;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class lect1 {
    static void main(String[] args) {
        HashMap<Integer,String> hashMap = new HashMap<>();
        hashMap.put(1,"Shivansh");
        hashMap.put(2,"Shukla");
     String  s=     hashMap.get(1);
        System.out.println(hashMap);
        System.out.println(s);

        // For checking that any key  && values exist in that hasMap we use contains(key), contains(value)
        System.out.println(hashMap.containsKey(1));

        // if want to iterate over the Map we use ****** Set *************
        // set is a  type of list which did not contains any type of duplicates in it

        Set<Integer> keys= hashMap.keySet();
        for(int i : keys){
            System.out.println(hashMap.get(i));
        }
        // direct bhi kr skte ha

        for(int i : hashMap.keySet()){
            System.out.println(hashMap.get(i));
        }
        // One more way for apply the loop in the  hashMap

        Set<Map.Entry<Integer,String>> entries = hashMap.entrySet();

        for(Map.Entry<Integer,String> entry : entries){
            System.out.println(entry.getKey()+":"+entry.getValue());
            if(hashMap.containsValue("Shivansh")){
                System.out.println(true);
            }
        }
        // UpperCase me values krni ha
        for(Map.Entry<Integer,String> entry : entries){
            entry.setValue(entry.getValue().toUpperCase());
            // by setValue  is used to set permanently
        }
        System.out.println(entries);

    }
}
