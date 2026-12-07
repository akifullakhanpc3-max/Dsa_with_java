package C17_bitmanipulation;

public class Count_set_bits {
    public static void main(String[] args) {
        int n= 15;
        int res=n;
        int count=0;
        while (res !=0) {
            int bitmask=1;
            int result=(res&1);
            // System.out.println(result);
            if(result==1){
                count++;
            }
            res= res>>1;
        }
        System.out.println(count);
    }
}
