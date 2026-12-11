//Verify voting eligibility for a person based on Gender (Male-18 & Female-21).
package DipakKumar;

public class assignment_2 {
    public static void main(String[] args) {
        int age = 8;
        char Gender = 'm';
        if (age >= 18 && Gender == 'm') {
            System.out.println("the person is eligible for voting");

        }
        else if (age >= 21 && Gender == 'f'){
            System.out.println("the person is eligible for voting");

        }
        else {
            System.out.println("the person is not eligible for voting");
        }



    }
}