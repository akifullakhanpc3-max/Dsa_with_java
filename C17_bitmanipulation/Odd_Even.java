package C17_bitmanipulation;

public class Odd_Even {
    public static void main(String[] args) {
        int a =10;
        //if odd lsb =1
        if ((a&1) == 0) {
            System.out.println("even");
        }else{
            System.out.println("odd");
        }


    }
}
