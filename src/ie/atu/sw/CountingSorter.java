package ie.atu.sw;

//Referred to "https://www.geeksforgeeks.org/counting-sort/" for this algorithm

public class CountingSorter implements ArraySorterator{

	@Override
	public int[] sorter(int[] arr) {
		
		int arrSize = arr.length;
        int maxRange = 0;
        
        /*
         * iterate over the array first to find the maximum value in the array.
         * In this case, we know the max value, as we set the range on the Random Number generator, 
         * but finding it this way makes the method more flexible and reusable
         */
        for (int i = 0; i < arrSize; i++) {
            maxRange = Math.max(maxRange, arr[i]);
        }
        
        //initialise a countArray, to count how many times each value occurs in the array to be sorted (arr)
        int[] countArray = new int[maxRange + 1];

        for (int i = 0; i < arrSize; i++) {
            countArray[arr[i]]++;
        }
        //this step updates the count array to tell us how many values less than or equal to the index should be in the sorted array
        for (int i = 1; i <= maxRange; i++) {
            countArray[i] += countArray[i - 1];
        }
        
        //initialise an output array to load the values into.
        int[] outputArray = new int[arrSize];
        
        
        for (int i = arrSize - 1; i >= 0; i--) {
            outputArray[countArray[arr[i]] - 1] = arr[i];//load values in reverse order into the sorted array
            countArray[arr[i]]--;	//decrement important for duplicate values to be sorted correctly
        }

        return outputArray;
	}

}
