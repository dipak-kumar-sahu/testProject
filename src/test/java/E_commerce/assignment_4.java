//Find the sum of all Integers divisible by
//3,5 & 7 b/w 1 & 1000.
package E_commerce;

public class assignment_4 {
    public static void main(String[] args){
        int sum=0;
        for(int i=1; i<=1000; i++){
            if(i%3==0 & i%5==0 & i%7==0){
                sum=sum+i;


            }
        }
        System.out.println(sum);
    }
}
