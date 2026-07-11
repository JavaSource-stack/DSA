package DSA.String;

public class ProblemOne {
    static void main(String[] args) {
        String s="()(()())(())";
        String s1="()(()())(())";
        char[] arr = s.toCharArray();
        StringBuffer sb = new StringBuffer();
        int c=0;
        String result="";
//        for(int i=0;i<arr.length;i++){
//            if(arr[i]=='('){
//                c++;
//                if(c>1){
//                    sb.append(arr[i]);
//                }
//            }
//            else if(arr[i]==')'){
//                if (c > 1) {
//                    sb.append(arr[i]);
//                }
//                c--;
//            }
//
//        }
        for (int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(ch=='('){
                if(c>0){
                    result+=ch;
                }
                c++;
            }
            else if(ch==')'){
                c--;
                if(c>0){
                    result+=ch;
                }
            }
        }
        System.out.println(result);
        System.out.println(sb.toString());



    }
}
