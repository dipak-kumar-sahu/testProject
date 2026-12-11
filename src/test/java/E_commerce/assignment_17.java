//  Find the number of 'a's in Hyderabad.
package E_commerce;

public class assignment_17 {
    void count(){
        String s="Hyderabad";
        int count=0;
        for (char ch:s.toCharArray()){
            if (ch=='a'){
                count +=1;

            }
        }
        System.out.println("number of a in "+s + count);
    }

    public static void main(String[] args) {
        assignment_17 obj=new assignment_17();
        obj.count();

    }
}
