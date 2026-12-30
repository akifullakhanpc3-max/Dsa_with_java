package C19_Recurssion;

public class Pow {
    // pritnting the power of x

    //O(N)
    static int power(int x, int n) {
        if (n == 0) return 1;
        return x * power(x, n - 1);
        // x^2 = x* x^(n-1)
    }

    //optimized of the code
    // if the pow is even we will devide into half-- case 1 
    //if it is odd  


    //O(log n)
    static  int optimized(int a, int n ){
        if(n==0){
            return  1;
        }
        
        // int half_power = optimized(a, n/2)*optimized(a, n/2);
        int half_power= optimized(a, n/2);
        half_power=half_power*half_power;
        
        if(n%2!=0) {
         half_power=a*half_power;   
        }
        return half_power;
    }

    public static void main(String[] args) {
        System.out.println(optimized(2, 5));
    }
}
