package DSA.String;

import java.util.Arrays;

public class ReverseWords {
    static void main(String[] args) {
        String s ="    hello    world  ";
          String [] arr= s.trim().split("\\s+");// here // used it is used to jha jha space hoga uthar se string ko thor deta ha
          // trim age piche ke spaces ko ktm kr deta ha
        // and //s+ use for Ek ya usse zyada continuous spaces ko ek hi delimiter treat karo

        System.out.println(arr.length);
        int i=0;
        int j=arr.length-1;
        while(i<j){
            String temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        System.out.println(Arrays.toString(arr));
        StringBuilder sb = new StringBuilder();
        for(int k=0;k<arr.length;k++){
            sb.append(arr[k]);
            if(k != arr.length-1){
                sb.append(" ");
            }
        }
        char [] arrr={'2','3','4'};
        for(int k=0;k<arrr.length;k++){
            int n=arrr[k]-'0';
            if(n%2==0){
                System.out.println(arrr[k]);
            }
        }
        System.out.println(sb.toString());
// without use of split and trim we do manually
//           char[] a=s.toCharArray();
//        System.out.println(a.To);
    }
}
