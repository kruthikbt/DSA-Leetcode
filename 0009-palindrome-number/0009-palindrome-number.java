class Solution {
    public boolean  isPalindrome(int x) {
       int dup = x;
       int reverse_num = 0;
       while( x>0){
        int ld = x%10;
        x = x/10;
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