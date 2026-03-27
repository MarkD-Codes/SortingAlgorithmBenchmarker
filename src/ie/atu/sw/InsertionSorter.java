package ie.atu.sw;

public class InsertionSorter implements ArraySorterator{	//written during CTA course as homework excercise, guided by Dominic Carr lecture
	
	public int[] sorter (int[] arr) {
		int i = 1;
		while(i < arr.length) {
			int j = i;
			
			while (j > 0 && (arr[j-1] > arr[j])) {
				int bigger = arr[j-1];
				int smaller = arr[j];
				arr[j-1] = smaller;
				arr[j] = bigger;
				j--;
			}
			i++;
		}
	return arr;			
	}

}
