//Find the sum of numbers in "H1DEr4B4D".
package DipakKumar;

import java.util.ArrayList;

public class assignment_12 {
    public static void main(String[] args) {
        String s="H1DEr4B4D";
        int sum=0;
        for (char a:s.toCharArray()){
            if (Character.isDigit(a)){
                sum=sum+(a-'0');

            }

        }
        System.out.println(sum);

    }
}
