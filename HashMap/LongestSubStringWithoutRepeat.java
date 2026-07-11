package DSA.HashMap;

import java.util.HashMap;

public class LongestSubStringWithoutRepeat {
    static void main(String[] args) {
        String s=" b";
        System.out.println(s.length());
        int maxl =0;
        int size=0;
        HashMap<Character,Integer> map = new HashMap<>();
       String str="";
        for(int i=0;i<s.length();i++){
            if(!map.containsKey(s.charAt(i))){
                str+=s.charAt(i);
                map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
            }else {
                size = str.length();
                maxl = Math.max(maxl, size);
                str = "";
                str += s.charAt(i);
            }
        }
        if(s.length()>0){
            if(str.length()>maxl) {
                System.out.println(str.length());
            }
        }
        else{
            System.out.println(maxl);
        }
//        for(int i=0;i<s.length();i++){
//            if(map.containsKey(s.charAt(i)))
//            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
//            else
//                map.put(s.charAt(i),1);
//
//        }
        System.out.println(map);
    }
}
