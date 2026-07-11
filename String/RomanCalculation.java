package DSA.String;

public class RomanCalculation {
    static void main(String[] args) {
        String s="MCMXCIV";
//        char [] arr= s.toCharArray();
//        String [] s1= new String[arr.length];
//        int n=arr.length-1;
//
//        for(int i=0;i< arr.length;i++){
//          if(arr[i]=='I'){
//              if(i!=n) {
//                  if (arr[i + 1] == 'V' || arr[i + 1] == 'X') {
//                      s1[i] = "-1";
//                  } else {
//                      s1[i] = "1";
//                  }
//              }
//              else {
//                  s1[i]="1";
//              }
//          }
//          else if(arr[i]=='V'){
//              s1[i]="5";
//          }
//          else if(arr[i]=='X') {
//              if (i != n) {
//                  if (arr[i + 1] == 'L' || arr[i + 1] == 'C') {
//                      s1[i] = "-10";
//                  } else {
//                      s1[i] = "10";
//                  }
//              }
//              else {
//                  s1[i]="10";
//              }
//          }
//          else if(arr[i]=='L'){
//              s1[i]="50";
//          }
//          else if(arr[i]=='C') {
//              if (i != n) {
//                  if (arr[i + 1] == 'D' || arr[i + 1] == 'M') {
//                      s1[i] = "-100";
//                  } else {
//                      s1[i] = "100";
//                  }
//              }
//              else {
//                  s1[i]="100";
//              }
//          }
//          else if(arr[i]=='D'){
//              s1[i]="500";
//          }
//          else if(arr[i]=='M'){
//              s1[i]="1000";
//          }
//        }
//        System.out.println(Arrays.toString(s1));

//        for(int i=0;i<arr.length;i++){
//            sum+=Integer.parseInt(s1[i]);
//
//        }
//        System.out.println(sum);

        // optimized approach
        int sum =0;
        int current=0;
        int prev=0;

       for(int i=0;i<s.length();i++){
           current = getvalue(s.charAt(i));
           if(current>prev){
               current-=prev;
               sum=sum-prev;
               sum+=current;
           }
           else {
               sum+=current;
           }
           prev=current;
       }
        System.out.println(sum);
    }
    public  static int getvalue(char c){
        switch (c){
            case 'I': return 1;
            case 'V': return 5;
            case 'X' : return 10;
            case 'L' : return 50;
            case 'C':return 100;
            case 'D': return 500;
            case 'M' : return 1000;
        }
        return 0;
    }
}
