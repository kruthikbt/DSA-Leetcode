package Basic_maths;

public class palindrome {
    public static void palind(int N){
        int reverse_num = 0;
        int dup = N;
        while(N > 0){
            int ld = N %10;
            N = N /10;
            reverse_num  = (reverse_num*10) + ld;

        }
        

        if(reverse_num == dup){
            System.out.println("Yes it is the palindrome");
        }
        else{
            System.out.println("Not a palindrome");
        }

        
    }


public static void main(String args[]){
    int N = 1;
   palind(N);
}

}