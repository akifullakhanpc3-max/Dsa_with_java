package C19_Recurssion;



public class NthFibancci {
    static int fibo(int n){
        if(n<1){
            return 0;
        }
        else if(n==1){
            return 1;
        }
        return fibo(n-1)+fibo(n-2);
    }
    public static void main(String[] args) {
        // System.out.println(fibo(26));
        for (int i = 0; i <= 10; i++) {
            System.out.println(fibo(i));
        }
    }    
}
