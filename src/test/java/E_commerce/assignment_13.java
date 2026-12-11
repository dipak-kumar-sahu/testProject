// Find the number of vowels in your name.
package DipakKumar;

public class assignment_13 {
    void vowel(String name){
        String s=name.toLowerCase();
        for (char ch: s.toCharArray()){
            if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                System.out.println(ch);

            }
        }
    }
    public static void main(String[] args) {
        assignment_13 obj=new assignment_13();
        obj.vowel("diPAk");

    }
}
