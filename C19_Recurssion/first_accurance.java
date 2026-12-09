package C19_Recurssion;

public class first_accurance {
    static int occurance(int[] arr,int i,int key){
        // if(arr.length-1 == i && arr[i] == key){
        //     return i;
        // }else if(arr.length-1 == i && arr[i] != key){
        //     return -1;
        // }

        if (i==arr.length) {
            return -1;
        }

        if (arr[i]==key) {
            return i;
        }
        
        return occurance(arr, i+1, key);
    }
    public static void main(String[] args) {
        int arr[] ={8,3,6,9,5,10,2,5,3};
        System.out.println(occurance(arr, 0, 50));

    }    
}
