package C19_Recurssion;



public class last_occurance {
    static int last(int []arr, int i,int key){
        if(i<0){
            return -1;
        }
        
        if(arr[i]==key){
            return i;
        }
        return last(arr, i-1, key);
    }

    //or

    static int occurance(int[] arr,int i,int key){
       if (i==arr.length) {
        return -1;
       }

       //for next
       int isfound= occurance(arr, i+1, key);
       if (isfound!=-1) {
        return isfound;
       }
       //check next
       if (arr[i]==key) {
        return i;
       }
    //    return occurance(arr, isfound+1, key);
    return isfound;       
    }
    public static void main(String[] args) {
        int arr[]= {1,2,3,4,4,1,4,2,5,8,9,3,2,4,68,0,5};
        
    System.out.println(last(arr, arr.length-1, 5)) ;
    System.out.println(occurance(arr, 0, 5));
    }
}
