// You are given an integer N. You need to return the number of digits in the number.
// The number will have no leading zeroes, except when the number is 0 itself.

package Basic_maths;

public class CountDigits {
    public static int  countDigits(int N) {
        int count =0;
         while(N >0){
             N = N/10;
            count ++;
            
        }
        return count;
    }
public static void main( String args[]){
    int N =23456;
    System.out.println(countDigits(N));
}
}



