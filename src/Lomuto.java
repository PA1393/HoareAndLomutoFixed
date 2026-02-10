public class Lomuto {
    
    /* Partitioning algorithm that returns the 
    expected index for the element at the pivot (pivot being last element in array/subarray) */

    public int LomutoPartition(int[] arr, int low, int high){
        
        int pivot = arr[high];
        int i = low-1; //i starts before first element            

              for(int j=low; j <= high-1; j++){

                 //if(arr[j] <= pivot swap arr[i] and arr[j])
                if(arr[j] <= pivot){
                    i++;
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }

           //Swap logic to place pivot in its final position
           int temp = arr[i+1];
           arr[i+1] = arr[high];
           arr[high] = temp;

           return i+1;

      
    }
}

