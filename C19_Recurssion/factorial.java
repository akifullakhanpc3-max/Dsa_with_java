package C19_Recurssion;

public class factorial {
    static int fac(int x){
        if (x==0) {
            return 1;
        }
        int n=x;
        n=n*fac(n-1);
        return x*(fac(x-1));
        // return n;
    }
    public static void main(String[] args) {
        System.out.println(fac(5));
    }
}
