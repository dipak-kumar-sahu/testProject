package DipakKumar;

public class assignment_16 {
    public void reverseString(String str){
        String reverse="";
        for (int i=0; i<str.length();i++){
            char ch=str.charAt(i);
            reverse=ch+reverse;
        }
        System.out.println(reverse);

    }
    public static void main(String[] args) {
        assignment_16 obj=new assignment_16();
        obj.reverseString("HELLO WORLD");

    }
}
