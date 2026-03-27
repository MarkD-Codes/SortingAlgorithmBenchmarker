package ie.atu.sw;

public class RandomArrayGenerator {

	// generates an array of random numbers between 1 and 1000 of size n

	public int[] randomArray(int n) {
		int[] array = new int[n];
		for (int i = 0; i < n; i++) {
			array[i] = (int) (Math.random() * 1000);
		}
		return array;
	}

}
