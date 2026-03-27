package ie.atu.sw;

import java.util.Arrays;

public class QuickSorter implements ArraySorterator{
	
	/*
	 * sorter method calls the private method QuickSort. We set the start index at 0 initially and the pivot
	 * is set to be the end of the array. BroCode on Youtube referred to when learning about Quicksort and writing
	 * this implementation: https://www.youtube.com/watch?v=Vtckgz38QHs
	 */

	@Override
	public int[] sorter(int[] arr) {
		
		int startOfArr = 0;
		int endOfArr = arr.length-1;
		
		quickSort(arr, startOfArr, endOfArr);	//start and end of array passed to select pivot
		
		return arr;
	}
	
	
	private int[] quickSort(int[] inputArray, int low, int high) {
		/*
		 * recursive function, so define base case first, ie. when input is just one element, quickSort does nothing, just returns.
		 * The partition method is where the swapping of elements is performed and the new pivot(s) for recursive steps 
		 */
		
		//when only one element remains in the passed in array (ie when we reach the base case), we do nothing 
		if(low < high) {
			int pivotIndex = partition(inputArray, low, high);	//calls partition based on the chosen pivot
			
			quickSort(inputArray, low, pivotIndex - 1);
            quickSort(inputArray, pivotIndex + 1, high);
		}
		
		return inputArray;
	}
	
	//method to choose new pivot points for recursive calls to quickSort
	private int partition (int[] inputArray, int low, int high) {
		// Choose the last element in the array as the pivot
        int pivot = inputArray[high];
        int i = low - 1; //defines the lower index as one less than start of array to be partitioned. This ensures swaps are made correctly  

        // Traverse through all elements
        for (int j = low; j < high; j++) {
            if (inputArray[j] <= pivot) {	// If element is smaller than or equal to pivot,  
                i++;						//increment i

                
                int temp = inputArray[i];	//and swap element at [i] with element at [j]
                inputArray[i] = inputArray[j];
                inputArray[j] = temp;
            }
        }

        // Swap the pivot element with the element at i+1: this puts pivot in final position
        int temp = inputArray[i + 1];
        inputArray[i + 1] = inputArray[high];
        inputArray[high] = temp;

        /*
         *  Return the index location of the most recently swapped element. Recursive Quicksort is now called on the 
         *  subsections of the array to left and right of this swapped element. 
         *  
         */
        return i + 1;
	}
}
