package E_commerce;

public class assignment_11 {
    void vote(int age, char gender){
        if(age>=18 & gender=='m'){
            System.out.println("Eligible for vote");
        } else if (age>=21 & gender=='f') {
            System.out.println("Eligible for vote");

        }
        else {
            System.out.println("Not eligible for vote");
        }

    }

    public static void main() {
        assignment_11 obj=new assignment_11();
        obj.vote(19,'f');

    }
}
