package C19_Recurssion;

public class Check_sorted {

    static boolean check(int arr[], int i) {
        if (arr.length-1 == i) {
            return true;
        }
        if (arr[i] > arr[i + 1]) {
            return false;
        }
        return check(arr, i+1);
    }

    public static void main(String[] args) {
        int arr[] = { 1, 2, 3, 2, 5, 6 };
        System.out.println(check(arr, 0));
    }
}
