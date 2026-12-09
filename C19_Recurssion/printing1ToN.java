package C19_Recurssion;

public class printing1ToN {
    //f(n) =  f(n-1)+n;
    static void print(int n){
        if(n<1){
            return;
        }
        print(n-1);
        System.out.print(n +" ");
    }
    
    public static void main(String[] args) {
        print(10);
    }
}
