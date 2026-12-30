package C19_Recurssion.practise;

public class practise {
    // find the occurance of the key using recursion

    static void find(int[] arr, int n, int key) {

        // base case
        if (n > arr.length - 1) {
            return;
        }

        if (arr[n] == key) {
            System.out.println(n + " ");
        }
        find(arr, n + 1, key);
    }

    // print the number in word format
    // 2019 - > two zero one nine

    static String print(int no) {
        int rem = no % 10;
        if (no == 0) {
            return "";
        }
        String str = "";
        switch (rem) {
            case 1:
                str = "one";
                break;
            case 2:
                str = "two";
                break;
            case 3:
                str = "three";
                break;
            case 4:
                str = "four";
                break;
            case 5:
                str = "five";
                break;
            case 6:
                str = "six";
                break;
            case 7:
                str = "seven";
                break;
            case 8:
                str = "eight";
                break;
            case 9:
                str = "nine";
                break;
            case 0:
                str = "zero";
                break;
            default:
                break;
        }
        return print(no / 10) + " " + str;

    }

    // to find the length of the string using recurssion

    static int length(String str) {
        if (str.length() == 0) {
            return 0;
        }
        return length(str.substring(1)) + 1;
    }

    // count of continueous substring ends with same character
    static int count(String Str, int i, int j, int n) {
        if (n == 1) {
            return 1;
        }
        if (n <= 0) {
            return 0;
        }
        // left right center
        int x = count(Str, i, j - 1, n - 1) + count(Str, i + 1, j, n - 1) - count(Str, i + 1, j - 1, n - 2);
        if (Str.charAt(i) == Str.charAt(j)) {
            x++;
        }
        return x;
    }

    public static void main(String[] args) {
        // first question

        int arr[] = { 2, 2, 3, 2, 1, 2, 4, 2, 5, 6, 8, 2, 3, 2, 2 };
        find(arr, 0, 2);

        // second quesiton
        int no = 2019;
        System.out.println(print(no));

        // third quesion
        System.out.println(length("hii"));

        // fourth question
        System.out.println(count("abcab", 0, 4, 5));

    }
}
