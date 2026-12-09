package C19_Recurssion;

public class Pow {
    // pritnting the power of x
    static int power(int x, int n) {
        if (n == 0) return 1;
        return x * power(x, n - 1);
        // x^2 = x* x^(n-1)
    }

    public static void main(String[] args) {
        System.out.println(power(2, 10));
    }
}
