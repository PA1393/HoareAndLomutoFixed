public class Hoare {
    
    /* Hoare Partitioning is a partitioning algorithm that 
    returns the split point index j (value before the expected index) */

    public int HoarePartition(int[] arr, int low, int high){

        
        int pivot = arr[low];
        int i = low-1; //i starts before first element
        int j = high +1; //j starts after last element
             

        while(true) { //continue until break out loop

            //Keep decremting j untl A[j] <= pivot
            do{
                j--;
            } while(!(arr[j] <= pivot));

            //Keep incrementing i until A[i] >= pivot
            do{
                i++;
            } while(!(arr[i] >= pivot));

            //if indexes meet up or pass one another
            if(i >= j){
                break;
            }

            //swap logic
            if(i < j){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }

        }

        return j;       

    }
      
    
}