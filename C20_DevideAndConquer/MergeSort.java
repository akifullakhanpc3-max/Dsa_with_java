package C20_DevideAndConquer;

import java.lang.reflect.Array;
import java.util.Arrays;

public class MergeSort {

    // step : devide by mid
    static void merge_sort(int arr[], int startIndex, int endingIndex) {
        // base case
        if (startIndex >= endingIndex) {
            return;
        }
        //kaam 
        int mid = startIndex + (endingIndex-startIndex)/2;
        merge_sort(arr, startIndex, mid); // left part asssume
        merge_sort(arr, mid+1, endingIndex);//right part
        merge(arr,startIndex,mid,endingIndex);
        //for merging we can write another function

    }
    public static void merge(int[] arr,int startIndex,int mid, int endingIndex){
        //left(0,3)=4 right(4,5)=3 -> 6
        int[] temp= new int[endingIndex-startIndex+1];

        int i=startIndex;//iterator for left part
        int j= mid+1;//iterator for right part
        int k=0;//for temp 

        while (i<= mid && j<=endingIndex) {
            if (arr[i]<arr[j]) {
                temp[k]=arr[i];
                i++;
            }else{
                temp[k]=arr[j];
                j++;
            }
            k++;
        }

        //for remaining ele
        //for left part
        while (i<=mid) {
            temp[k++]=arr[i++];
        }
        //for right part
        while (j<=endingIndex) {
            temp[k++]=arr[j++];
        }

        //place the temp ele to arr
        for (int k2 = 0,si=startIndex; k2 < temp.length; k2++,si++) {
            arr[si]= temp[k2];
        }
    }

    // mid = si+ (ei-si)/2
    public static void main(String[] args) {
        int arr[] = { 6, 3, 9, 5, 2, 8 };
        merge_sort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}
