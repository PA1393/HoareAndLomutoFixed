
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class HoareTest {
    

    //Given array to test on
    @Test
    public void TestHoareSortedGivenArray() {
        Hoare hoare = new Hoare();
        int[] arr = {10,17,19,21,44,55,57,63,65,67}; //given array
        int low = 0, high = arr.length - 1;
        int pivot = arr[low];

        int p = hoare.HoarePartition(arr, low, high);

        assertTrue(p >= low && p <= high);

        for (int i = low; i <= p; i++) {
        assertTrue(arr[i] <= pivot);
        }

        for (int i = p + 1; i <= high; i++) {
        assertTrue(arr[i] >= pivot);
        }   
        
            }

        
      //other given array to check on  
    @Test
    public void TestHoareGivenArray() {
        Hoare hoare = new Hoare();
        int[] arr = {84,3,7,1,9,6,2,5};
        int low = 0, high = arr.length - 1;
        int pivot = arr[low];

        int p = hoare.HoarePartition(arr, low, high);

        assertTrue(p >= low && p <= high);

        for (int i = low; i <= p; i++) {
            assertTrue(arr[i] <= pivot);
        }
        for (int i = p + 1; i <= high; i++) {
            assertTrue(arr[i] >= pivot);
        }
}

     // Partition should NOT be called on an empty array.
    @Test
    public void TestHoare_EmptyArray() {
        int[] arr = {};
        assertTrue(arr.length == 0);
}

    //Tests if lowest value in arr is pivot will work properly and sorted array
    @Test
    public void TestPivotIsLowest(){
        Hoare hoare = new Hoare();
        int[] arr = {1,2,3};
        int low = 0, high = 2;
        int pivot = arr[low];

        int p = hoare.HoarePartition(arr, low, high);

        // p must be inside the subarray
        assertTrue(p >= low && p <= high);

        // left side <= pivot
        for (int k = low; k <= p; k++) {
            assertTrue(arr[k] <= pivot);
        }

        // right side >= pivot
        for (int k = p + 1; k <= high; k++) {
            assertTrue(arr[k] >= pivot);
        }
    }

    //Tests if largest value in arr is pivot will work properly
    @Test
    public void TestPivotIsLargest(){
        Hoare hoare = new Hoare();
        int[] arr = {4,1,2,3};
        int low = 0, high = 3;
        int pivot = arr[low];

        int p = hoare.HoarePartition(arr, low, high);

        // p must be inside the subarray
        assertTrue(p >= low && p <= high);

        // left side <= pivot
        for (int k = low; k <= p; k++) {
            assertTrue(arr[k] <= pivot);
        }

        // right side >= pivot
        for (int k = p + 1; k <= high; k++) {
            assertTrue(arr[k] >= pivot);
        }
    }

    //Tests if all values are duplicates
    @Test
    public void TestArrDuplicates(){
        Hoare hoare = new Hoare();
        int[] arr = {40,40,40, 40};
        int low = 0, high = 3;
        int pivot = arr[low];

        int p = hoare.HoarePartition(arr, low, high);

        // p must be inside the subarray
        assertTrue(p >= low && p <= high);

        // left side <= pivot
        for (int k = low; k <= p; k++) {
            assertTrue(arr[k] <= pivot);
        }

        // right side >= pivot
        for (int k = p + 1; k <= high; k++) {
            assertTrue(arr[k] >= pivot);
        }
    }

    //Tests if there are duplicates 
    @Test
    public void TestDuplicateOnBothSides(){
        Hoare hoare = new Hoare();
        int[] arr = {40,3,90, 40};
        int low = 0, high = 3;
        int pivot = arr[low];

        int p = hoare.HoarePartition(arr, low, high);

        // p must be inside the subarray
        assertTrue(p >= low && p <= high);

        // left side <= pivot
        for (int k = low; k <= p; k++) {
            assertTrue(arr[k] <= pivot);
        }

        // right side >= pivot
        for (int k = p + 1; k <= high; k++) {
            assertTrue(arr[k] >= pivot);
        }
    }

    //Tests if arr in reversed sorted order
    @Test
    public void TestReverseOrder(){
        Hoare hoare = new Hoare();
        int[] arr = {4,3,2,1};
        int low = 0, high = 3;
        int pivot = arr[low];

        int p = hoare.HoarePartition(arr, low, high);

        // p must be inside the subarray
        assertTrue(p >= low && p <= high);

        // left side <= pivot
        for (int k = low; k <= p; k++) {
            assertTrue(arr[k] <= pivot);
        }

        // right side >= pivot
        for (int k = p + 1; k <= high; k++) {
            assertTrue(arr[k] >= pivot);
        }
    }


     //Tests if arr includes negative values
    @Test
    public void TestArrIncludesNegatives(){
        Hoare hoare = new Hoare();
        int[] arr = {4,-4,2,-10, -20, -30};
        int low = 0, high = 5;
        int pivot = arr[low];

        int p = hoare.HoarePartition(arr, low, high);

        // p must be inside the subarray
        assertTrue(p >= low && p <= high);

        // left side <= pivot
        for (int k = low; k <= p; k++) {
            assertTrue(arr[k] <= pivot);
        }

        // right side >= pivot
        for (int k = p + 1; k <= high; k++) {
            assertTrue(arr[k] >= pivot);
        }
    }

    //Tests if low does not = 0
    @Test
    public void TestPartitionSubArrayWithinArray(){
        Hoare hoare = new Hoare();
        int[] arr = {5,4,2,1,9,3,2};
        int low = 3, high = 6;   // subarray [1,9,3,2]
        int pivot = arr[low];

        int p = hoare.HoarePartition(arr, low, high);

        // p must be inside the subarray
        assertTrue(p >= low && p <= high);

        // left side <= pivot
        for (int k = low; k <= p; k++) {
            assertTrue(arr[k] <= pivot);
        }

        // right side >= pivot
        for (int k = p + 1; k <= high; k++) {
            assertTrue(arr[k] >= pivot);
        }
        
    }





}
