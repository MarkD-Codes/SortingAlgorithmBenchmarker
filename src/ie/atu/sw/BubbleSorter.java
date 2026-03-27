package ie.atu.sw;

public class BubbleSorter implements ArraySorterator{

	@Override
	public int[] sorter(int[] arr) {	//bubble sort implementation guided by Geeks for Geeks: https://www.geeksforgeeks.org/java-program-for-bubble-sort/
		
		int n = arr.length;
		
		for (int i=0; i < n-1; i++) {
			for (int j = 0; j < n - i - 1; j++) {	// j < n - i -1 prevents algorithm from examining the last-sorted-element twice
				if(arr[j] > arr[j+1]) {
					int larger = arr[j];
					int smaller = arr[j+1];
					arr[j] = smaller;
					arr[j+1] = larger;
					
				}
			}
		}
		
		return arr;
	}

}
