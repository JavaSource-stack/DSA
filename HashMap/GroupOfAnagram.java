package DSA.HashMap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GroupOfAnagram {
    private static String frequencyCount(String s){
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(map.containsKey(c)){
                map.put(c,map.getOrDefault(c,0)+1);
            }
            else{
                map.put(c,1);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char c = 'a'; c <= 'z'; c++){
            if(map.containsKey(c)){
                sb.append(c).append(map.get(c));
            }
        }
        return sb.toString();
    }
    static void main(String[] args) {
        String  [] strs = {"eat","tea","tan","ate","nat","bat"};
        int n=strs.length;
        Map<String, List<String>> map = new HashMap<>();
        for( String str : strs){
       String freq = frequencyCount(str);
       if(map.containsKey(freq)){
           map.get(freq).add(str);
       }
       else{
           List<String> list = new ArrayList<>();
           list.add(str);
           map.put(freq,list);
       }
        }
        System.out.println(map.values());
    }
}
