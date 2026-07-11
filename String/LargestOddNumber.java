package DSA.String;

public class LargestOddNumber {
    static void main(String[] args) {
        String s="4306";
        char[] st=s.toCharArray();
        StringBuilder sb = new StringBuilder();
        int size=0;
        for(int i=st.length-1;i>=0;i--){
            int j =st[i]-'0';
            if(j%2!=0){
                size=i;
                break;
            }
        }
        if(size!=0) {
            for (int i = 0; i <=size; i++) {
                int j = st[0] - '0';
                if (st[i] != '0') {
                    sb.append(st[i]);

                } else if (st[i] == '0' && i != 0) {
                    sb.append(st[i]);
                }
            }
        }
        else {
            int j=st[size]-'0';
            if(j%2!=0){
                sb.append(st[size]);
            }
            else{
                System.out.println("Nothing");
            }
        }
        // optimize version


        System.out.println(sb.toString());
    }
}
