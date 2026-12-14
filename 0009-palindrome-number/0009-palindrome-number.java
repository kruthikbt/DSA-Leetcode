class Solution {
    public boolean  isPalindrome(int a) {
       int dup = a;
       int reverse_num = 0;
       while( a> 0){
        int ld = a%10;
        a = a/10;
        reverse_num = (reverse_num *10)+ld;
       } 
       


       if (reverse_num == dup){
            return true;
       }
       else{
            return false;
       }
    }
}