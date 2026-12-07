package C19_Recurssion;



public class fibonacci_series {
    static int fibo(int n){
        if(n<1){
            return 0;
        }
        return n+fibo(n-1);
    }
    public static void main(String[] args) {
        System.out.println(fibo(4));
    }    
}
