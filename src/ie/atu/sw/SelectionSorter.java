package ie.atu.sw;

public class SelectionSorter implements ArraySorterator{
	
	
	public int[] sorter(int[] arr) {	//written during CTA course as homework excercise, guided by Dominic Carr lecture
		
		int n = arr.length;
		
		for(int i = 0; i < n-1; i++) {
			int minIndex = i;
			for (int j = i+1; j < n; j++) {
				if (arr[j] < arr[minIndex]) {
					minIndex = j; //sets the minIndex by iterating over array and comparing each element with arr[j]
				}
				
			}
			int smallest = arr[minIndex]; // moves smallest element to start of unsorted portion of the array
			int swapWith = arr[i];
			arr[minIndex] = swapWith;
			arr[i] = smallest;
		}
		
		return arr;
	}


	

}
