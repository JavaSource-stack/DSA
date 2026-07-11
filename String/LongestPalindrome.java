package DSA.String;

import java.util.Arrays;

public class LongestPalindrome {
    static void main(String[] args) {
        String s= "abaaacdbb";
        int [] lower = new int [26];
        for( int i=0;i<s.length();i++){
            if(s.charAt(i)>='a'){
                lower[s.charAt(i)-'a']++;
            }
        }
        System.out.println(Arrays.toString(lower));
        int count=0;
        Boolean odd= false;
        for(int j=0;j<lower.length;j++){
            if(lower[j]%2==0){
                count+=lower[j];
            }
            else if(lower[j]%2==1){
                odd=true;
                count+=lower[j]-1;
            }
        }
        if (odd == true) {
            count++;
        }
        System.out.println(count);
    }
}
