package E_commerce;

public class assignment_8 {
    public static void main(String[] args){
        int count=0;
        int num=70;
        for(int i=1; i<=num; i++){
            if(num%i==0){
                count=count+1;
            }
        }
        if(count>2){
            System.out.println("The number is not prime" + num);
        }
        else{
            System.out.println("The number is prime" + num);
        }
    }
}
