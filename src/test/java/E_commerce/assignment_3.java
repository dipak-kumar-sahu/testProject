//If a number is divisible by 3, print 3.
//If a number is divisible by 5, print 5.
//If a number is divisible by 7, print 7.
//Otherwise, print the same number.
//Ex: 2 -> Print 2., 6 -> Print 3.
//15 -> Print "35". 105-> Print "357".
package DipakKumar;

public class assignment_3 {
    public static void main(String[] args){
        int num=19;
        if(num%3==0){
            System.out.println("3");
        }
        if (num%5==0) {
            System.out.println("5");

        }
        if (num%7==0) {
            System.out.println("7");

        }
        if(num%3!=0 & num%5!=0 & num%7!=0){
            System.out.println(num);
        }


    }
}
