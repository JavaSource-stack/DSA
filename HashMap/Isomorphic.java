package DSA.HashMap;

import java.util.HashMap;

public class Isomorphic {
    static void main(String[] args) {
//        int map1[]=new int[256];
//        int map2[]=new int[256];
//
//        if(s.length()!=t.length())
//            System.out.println(true);
//
//
//        for(int i=0;i<s.length();i++)
//        {    char c1= s.charAt(i);
//            char c2 = t.charAt(i);
//            if(map1[c1]!=map2[c2])
//                System.out.println(false);
//
//            map1[c1]=i+1;
//            map2[c2]=i+1;
//        }
//        System.out.println(true);
        String s ="paper";
        String t = "title";
        HashMap<Character,Character> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char index = s.charAt(i);
            char value = t.charAt(i);
            if(map.containsKey(index)){
                if(map.get(index)!=value){
                    System.out.println(false);
                    break;
                }
                else {
                    map.put(index,value);
                }
            }
            else{
                if(map.containsValue(value)){
                    System.out.println(false);
                }
                map.put(index,value);
            }
        }
        System.out.println(map);
        System.out.println(true);
    }

}
