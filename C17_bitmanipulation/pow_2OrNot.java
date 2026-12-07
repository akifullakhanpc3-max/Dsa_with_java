package C17_bitmanipulation;

public class pow_2OrNot {
 public static void main(String[] args) {
    int n =12;

    //4->100 3->011 4&3->000
    int res = n&(n-1);
    if( res!=0){
        System.out.println("not");
    }else{
        System.out.println("yes");
    }
 }   
}
