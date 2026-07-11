package DSA.String;

import java.util.Arrays;

public class MaxDepthParenthesis {
    static void main(String[] args) {
        String s="()()()";
        char[] arr=s.toCharArray();
        int count =0;
        int maxcount=0;
        System.out.println(Arrays.toString(arr));
        for(int i=0;i<arr.length;i++){
            if(arr[i]=='('){
                count++;
                maxcount=Math.max(maxcount,count);
            }
            else if(arr[i]==')'){
                count--;
            }
        }
        System.out.println(maxcount);
    }
}
