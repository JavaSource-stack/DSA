package DSA;

public class OncesAppear {
    static void main(String[] args) {
        int [] a={0,1,1,2,2,3,3,5,6,5,6};
        int x=0;
        for(int i=0;i<a.length;i++){
            x=x^a[i];
        }
        System.out.println(x);


    }
}
