package DSA.String;

public class LargestPalindrome {
    static void main(String[] args) {
        String s="aabcd";
        StringBuilder sb= new StringBuilder();
        int st=0;
        int max=1;
        int l,r;
        for(int i=1;i<s.length();i++){
            l =i-1;
            r =i;
            // even
            while(l>=0 && r<s.length()&& s.charAt(l)==s.charAt(r) ){
                if(r-l+1>max){
                    st=l;
                    max=r-l+1;
                }
                l-=1;
                r+=1;
            }
            l=i-1;
            r=i+1;
            // odd
            while(l>=0 && r<s.length()&& s.charAt(l)==s.charAt(r)){
                if(r-l+1>max){
                    max=r-l+1;
                    st=l;
                }
                l-=1;
                r+=1;
            }
        }
        System.out.println(st);
        System.out.println(max);
        for(int i=st;i<st+max;i++){
            sb.append(s.charAt(i));
        }
        System.out.println(sb.toString());
        String string = "aaaa";
        System.out.println(string.length());


    }
}
