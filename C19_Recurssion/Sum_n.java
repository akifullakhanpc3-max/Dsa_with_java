package C19_Recurssion;

public class Sum_n {
    static int sum(int n){
        if(n==1){
            return 1;
        }
        int x = n+sum(n-1);
        return x;
    }
    /**
     * @param args
     * @throws ArithmaticException
     */
    public static void main(String[] args) {
        int n =5;
        int sum = n*(n+1)/2;
        System.out.println(sum(n));
        System.out.println(sum);
    }
}
