package DSA.String;

public class ValidatePalindrome {
    static void main(String[] args) {
        String s="A man, a plan, a canal: Panama";
        String cleaned = s.toLowerCase().replaceAll("[^a-z]", "");
        System.out.println(cleaned);
        StringBuilder  s2 =  new StringBuilder(cleaned);
        String reversed = s2.reverse().toString();

        if(cleaned.equals(reversed)) System.out.println(true);
    }
}
