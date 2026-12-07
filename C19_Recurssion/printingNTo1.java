package C19_Recurssion;

public class printingNTo1 {
    static void printing(int n){
        if(n==0){
            return;
        }
        System.out.print(n+" ");
        printing(n-1);
    }    
    public static void main(String[] args) {
        printing(10);
    }   
}
