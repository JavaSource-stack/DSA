package DSA.String;

public class Solution {
    static void main() {
        String s = "words and 987";
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ' ') {
                continue;
            } else if (s.charAt(i) == '-') {
                result.append(s.charAt(i));
            } else if (Character.isLetter(s.charAt(i))) {
                break;
            } else if (s.charAt(i) == '0') {
                if (i == 0) {
                    continue;
                } else {
                    result.append(s.charAt(i));
                }
            } else {
                result.append(s.charAt(i));
            }
        }
        if (result.length()>0) {
            System.out.println(Integer.parseInt(result.toString()));
        } else {
            System.out.println(0);
        }
    }
}
