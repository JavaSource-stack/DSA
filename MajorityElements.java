package DSA;

public class MajorityElements {
    static void main(String[] args) {
        int [] a={1, 0, 7, 1, 7, 7, 2, 7, 7};
        int x=a.length/2;
        int count=0;
        int b=0;
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a.length;j++){
                if(a[j]==a[i]){
                 count++;
                }
            }

            if(count>x){
               b=a[i];
               break;
            }
        }
        System.out.println(b);
    }
}
