package ie.atu.sw;

public class BenchMarkTimer {
	
public double benchmarkTest(int[] inputArray, ArraySorterator arraySorter) {	//benchmarking method taken from Dominic Carr's lecture on Benchmarking
		
		long startTime = System.nanoTime(); //time stamp when sort starts
		arraySorter.sorter(inputArray);
		long endTime = System.nanoTime();	//time stamp when sort finishes
		long elapsedTime = endTime - startTime; //total duration of time required to complete sort
		double elapsedMillis = elapsedTime/1000000.0;	//convert nano seconds to milliseconds
		return elapsedMillis; //return the time taken to sort
		
	}

}
