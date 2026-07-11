package DSA.BinarySearch;

public class findSmallestLetterInTarget {
    static void main(String[] args) {
        char [] letters= {'x','x','y','y'};
         char target='z';
         int st=0;
         int end= letters.length-1;
         int mid;
         char ans ='a';
         int largest=Integer.MAX_VALUE;
         while(st<=end){
             mid=(st+end)/2;
              if((int)letters[mid]> (int)target){
                  largest=Math.min(largest,(int)letters[mid]);
                  ans=(char)largest;
                  end=mid-1;
              }
              else if((int)letters[mid]<=(int)target){
                  st=mid+1;
              }
              else{
                  end=mid-1;
              }
         }
         if(ans=='a'){
             ans=letters[0];
         }
        System.out.println(ans);
    }
}
