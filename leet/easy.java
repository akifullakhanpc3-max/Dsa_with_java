package leet;
class Solution {
    public static boolean isPalindrome(int x) {
        int rev=0;
        int n=x;
        if(x<0){
            return false;
        }
        while(x>0){
            int temp = x%10;
            rev = rev*10 + temp;
            x/=10;
        }

        System.out.println(rev);
        System.out.println(x);
        if(n == rev){
            return true;
        }
        return false;
    }
}
public class easy {
    public static void main(String[] args) {
        System.out.println(Solution.isPalindrome(121));
    }
    
}
