//Print the element of an array but only on odd indexes.
package E_commerce;

public class assignment_6 {
    public static void main(String[] args){
        int[] a={10,20,30,40,50,60};
        for(int i=0; i<=a.length-1; i+=2 ) {
            System.out.println(a[i]);
        }
    }
}
