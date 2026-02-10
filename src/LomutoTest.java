import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

public class LomutoTest {
    
    
    @Test
    public void TestLomuto_GivenSortedArray() {
        Lomuto lomuto = new Lomuto();
        int[] arr = {10, 17, 19, 21, 44, 55, 57, 63, 65, 67};

        int expected = 2;

        assertEquals(expected, lomuto.LomutoPartition(arr, 0, 2));

}

    @Test
    public void TestLomuto_GivenRandomArray() {
        Lomuto lomuto = new Lomuto();
        int[] arr = {84, 3, 7, 1, 9, 6, 2, 5};

       int expected = 1;

      assertEquals(expected, lomuto.LomutoPartition(arr, 0, 2));

    
    } 
    
    // Partition should NOT be called on an empty array.
    @Test
    public void TestLomuto_EmptyArray() {
        int[] arr = {};
        assertTrue(arr.length == 0);
}


    
    
    
    //Tests if Lomuto will work properly on a sorted array
    @Test
    public void TestPivotIsLowest(){
        Lomuto lomuto = new Lomuto();
        int[] arr = {1,2,3};
        int expected = 2;
        assertEquals(expected, lomuto.LomutoPartition(arr, 0, 2));
    }

    //Tests if largest value in arr is pivot will work properly
    @Test
    public void TestPivotIsLargest(){
        Lomuto lomuto = new Lomuto();
        int[] arr = {4,1,2,3, 10};
        int expected = 4;
        assertEquals(expected, lomuto.LomutoPartition(arr, 0, 4));
    }

    //Tests if all values are duplicates
    @Test
    public void TestArrDuplicates(){
        Lomuto lomuto = new Lomuto();
        int[] arr = {40,40,40, 40};
        int expected = 3;
        assertEquals(expected, lomuto.LomutoPartition(arr, 0, 3));
    }

    //Tests if there are duplicates  on both ends
    @Test
    public void TestDuplicateOnBothSides(){
        Lomuto lomuto = new Lomuto();
        int[] arr = {40,3,90, 40};
        int expected = 2;
        assertEquals(expected,lomuto.LomutoPartition(arr, 0, 3));
    }

    //Tests if arr in reversed sorted order (pivot is smallest)
    @Test
    public void TestReverseOrder(){
        Lomuto lomuto = new Lomuto();
        int[] arr = {4,3,2,1};
        int expected = 0;
        assertEquals(expected, lomuto.LomutoPartition(arr, 0, 3));
    }


     //Tests if arr includes negative values
    @Test
    public void TestArrIncludesNegatives(){
        Lomuto lomuto = new Lomuto();
        int[] arr = {4,-4, 2,-10, -20, -30, 3};
        int expected = 5;
        assertEquals(expected, lomuto.LomutoPartition(arr, 0, 6));
    }

    //Tests if low does not = 0
    @Test
    public void TestPartitionSubArrayWithinArray(){
        Lomuto lomuto = new Lomuto();
        int[] arr = {5,4,2,1,9,3,2};
        int expected =4;
        assertEquals(expected, lomuto.LomutoPartition(arr, 3, 6));
    }



}

