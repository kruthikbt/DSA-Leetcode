package Basic_maths;

public class reverseNumber {
    public static int reverseNum(int N) {
        int reverse_num = 0;
        while( N > 0){
            int ld = N%10;
            N = N/10;
            reverse_num= (reverse_num *10) + ld;
        }
        return reverse_num; 

    }


public static void main( String args[]){
   int  N = 1234;
    System.out.println(reverseNum(N));
}

}

