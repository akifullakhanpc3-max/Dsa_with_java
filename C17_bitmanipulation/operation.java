package C17_bitmanipulation;

public class operation {

    static void ger_ith_bit(int number, int i) {
        int ans = number >> i;

        System.out.println((ans & 1));

        // or
        System.out.println(number & (1 << i));
        // here i is the bit mask
    }

    static void set_ith_bit(int number, int i, int set) {
        System.out.println(number | (set << i));
    }

    static void clear_bit(int number, int i) {
        int bitmask = 1 << i;
        System.out.println(number ^ bitmask);

        // or

        System.out.println(number & (~bitmask));
    }

    // update ith bit
    static void update_ith_bit(int number, int i, int set) {
        int bitmask = set << i;
        System.out.println(number ^ bitmask);

        // or
        if (set == 0) {
            clear_bit(number, i);
        } else {
            set_ith_bit(number, i, set);
        }
    }

    static void last_ith_bit(int number, int i) {
        // ~0 = 111111111111111 === -1

        // clearing last ith bit
        int bitmask = ~0 << i;
        System.out.println(number & bitmask);
    }

    // clear the range of the bit
    static void clear_the_range(int number, int i, int j) {
        // set to 0
        // int a = ~0<<(end+1);
        // int b= ~0>>(start-1);
        //100111010011 
        //bit mask = 1111 000000 11

        int a = ~0<<(j+1);
        int b = (1<<i)-1;
        int bitmask =  a|b;
        System.out.println(number&bitmask);

    }

    public static void main(String[] args) {
        ger_ith_bit(6, 0);
        set_ith_bit(9, 1, 2);
        clear_bit(10, 1);
        update_ith_bit(3, 2, 1);
        last_ith_bit(15, 2);
        clear_the_range(10, 2, 4); 
    }
}
