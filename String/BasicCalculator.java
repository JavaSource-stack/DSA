package DSA.String;

public class BasicCalculator {
    public static void main(String[] args) {   // FIX 1
        String st = "5+4";

        // FIX 2: correct split
        String[] array = st.split("");

        for (int i = 0; i < array.length; i++) {
            System.out.println(array[i]);
        }

        String s = "";
        int a = 0;
        int b = 0;   // FIX 3: second operand

        for (int i = 0; i < array.length; i++) {

            if (!array[i].equals("+") &&
                    !array[i].equals("-") &&
                    !array[i].equals("*") &&
                    !array[i].equals("/")) {

                // FIX 4: parse number properly
                if (a == 0) {
                    a = Integer.parseInt(array[i]);
                } else {
                    b = Integer.parseInt(array[i]);
                }

            } else {
                s = array[i];   // FIX 5: direct assign
            }
        }

        int result = 0;   // FIX 6: declare once

        switch (s) {
            case "+":
                result = a + b;
                break;
            case "-":
                result = a - b;
                break;
            case "*":
                result = a * b;
                break;
            case "/":
                result = a / b;
                break;
        }
        System.out.println(a + s + b +" "+ " = " +" "+ result);
    }
}