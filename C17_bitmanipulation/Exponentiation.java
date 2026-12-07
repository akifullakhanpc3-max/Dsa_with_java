package C17_bitmanipulation;

public class Exponentiation {
    public static void main(String[] args) {
        int a=5;
        int pow =3;
        int ans=1;
        while (pow>0) {
            if((pow&1 )!=0){
                ans=ans*a;
            }
            a*=a;
            pow=pow>>1;
        }
        System.out.println(ans);
    }
}
