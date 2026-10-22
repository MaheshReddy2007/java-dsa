package sortings;
// Online Java Compiler (Editor)
// Write and run Java online using this editor.
import java.util.Arrays;
class MergeSort {
    static void mergeSort(int[] arr,int low,int high)
    {
        if(low<high){
        int mid = low+(high-low)/2;
        mergeSort(arr,low,mid);
        mergeSort(arr,mid+1,high);
        merge(arr,low,mid,high);
        }
        return;
    }
    static void merge(int[] arr,int low,int mid,int high)
    {
        int[] temp = new int[arr.length];
        int i = low,j = mid+1,k=0;
        while(i<=mid && j<=high)
            {
                if(arr[i]<=arr[j])
                {
                    temp[k] = arr[i];
                    i++;
                    k++;
                }else{
                    temp[k] = arr[j];
                    j++;
                    k++;
                }
            }
        while(i<=mid)
            {
                temp[k] = arr[i];
                i++;
                k++;
            }
        while(j<=high)
            {
                temp[k] = arr[j];
                j++;
                k++;
            }
        for (i = low, k = 0; i <= high; i++, k++) {
            arr[i] = temp[k];
        }
    }
    public static void main(String[] args) {
        int[] arr = {10,15,11,3,1,15,4,18,25,21};
        System.out.println(Arrays.toString(arr));
        mergeSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
}