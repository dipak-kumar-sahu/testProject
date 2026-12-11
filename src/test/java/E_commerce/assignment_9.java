// Print the Fibonacci Series b/w 1 & 50. Get their Sum as well.
package E_commerce;

public class assignment_9 {
    static void main() {
        int a=0;
        int b=1;
        int c=0;
        int sum=0;
        while(a<=50){
            System.out.println(a);
            sum=sum+a;
            c=a+b;
            a=b;
            b=c;

        }
        System.out.println("Total sum is " +sum);
    }
}
