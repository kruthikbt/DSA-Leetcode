package Basic_maths;

public class Amstrong {
    public static void amstrong(int N) {
        int reverse_num =0;
        int dup = N;
        int sum =0;
        while(N >0){
            int ld = N%10;
            N  = N/10;
            reverse_num = (reverse_num *10) +ld;
            sum  = sum + (ld*ld*ld);
        }

        if(sum == dup){
            System.out.println("The given number is Amstrong Number");
        }
        else{
            System.out.println("It is not Amstrong Number");
        }


    }

    public static void main(String[] args) {
        int N =371;
        amstrong(N);
    }
}
