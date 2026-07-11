package DSA;

public class BasicFunction {
    static void swap(int a){
        a=9;
    }


    static void main(String[] args) {
        int a=10;
        swap(a);
        System.out.println(a);
    }
}
//✅ What happens internally:
//
//Array ek object hota hai.
//
//a variable ke andar array ka address/reference stored hota hai
//
//Java us reference ki copy pass karta hai
//
//But dono references same array ko point kar rahe hote hain
//
//Isliye a[0] change karne se original array change ho jaata hai ✅