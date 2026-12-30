package C19_Recurssion;

public class friends_pairing {
 //there may b two ways single and pair


 //choice   - single and choice 
 //if single n n-1
 //if couple n-1can make from every where (*)f(n-2)
 static int ways(int n){
    if (n==1 || n==2) {
        return n;
    }
    //      single + pair
    return ways(n-1)+ (n-1)*ways(n-2);
 }
 public static void main(String[] args) {
    int n = ways(4);
    System.out.println(n);
 }
 
}
