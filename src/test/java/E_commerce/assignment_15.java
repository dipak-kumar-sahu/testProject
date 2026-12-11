package DipakKumar;

public class assignment_15 {
    public void upperCase(String str){
        String result="";
        for (int i=0; i<str.length();i++){
            char ch=str.charAt(i);
            if (ch>='a' && ch<='z'){
                ch= (char) (ch-32);

            }
            result += ch;
        }
        System.out.println(result);

    }
    public static void main(String[] args) {
        assignment_15 obj=new assignment_15();
        obj.upperCase("HelloWORLD");

    }
}
