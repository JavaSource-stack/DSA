package DSA.String;

public class RotateString {
    static void main(String[] args) {
        String s="abcde";
        String goal ="cdeab";
        String ans="";

//        int end=s.length();
//        for(int i=0;i<=s.length()-1;i++){
//            ans =s.substring(i+1,end)+s.substring(0,i+1);
//            if(ans.equals(goal)){
//                System.out.println("Yes");
//                break;
//            }
//        }
        //  optimized  version
        ans=s+s;
        if(ans.contains(goal)){
            System.out.println(true);
        }
        else {
            System.out.println(false);
        }
       System.out.println(ans);
        System.out.println("NO");
    }
}
