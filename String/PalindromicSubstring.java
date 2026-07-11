package DSA.String;

public class PalindromicSubstring {
    static void main(String[] args) {
        String  str ="aba";
        int len= str.length();
        System.out.println(len);
        int count =0;
        for (int i=0;i<str.length();i++){
            String s="";
            StringBuilder str1= new StringBuilder();
            for(int j=i;j<str.length();j++){
                str1.append(str.charAt(j));
                s=s+str.charAt(j);
                if(new StringBuilder(str1).reverse().toString().equals(s)){

                    // here we make a copy of the stringBuilder because stringBuilder permanently reverse ho ja rha that' why we use the copy of it for checking reverse or palindromic
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
