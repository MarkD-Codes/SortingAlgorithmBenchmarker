package ie.atu.sw;

import java.text.DecimalFormat;
import java.util.Map;

public class TableToConsoleWriter {
	//Java method to allow us to format doubles, specifying four decimal places in this case
		DecimalFormat df = new DecimalFormat("#.####");
	
	/*
	 * Website referenced to aid in producing formatted table:
	 * https://www.theserverside.com/blog/Coffee-Talk-Java-News-Stories-and-Opinions/Java-print-table-format-printf-chart-console-scanner-println-line
	 * 
	 * This method takes in a map of key:value pairs, a String and an array. 
	 * In our case, the String is the name of the Sorting algorithm being benchmarked, the array is the set of reference array-sizes that each sort method
	 * is being tested against and the map contains the Size-Of-Array-Being-Sorted:Average-Time-Taken_To-Sort k:v pair for the sort method in question.
	 * The programme can be tweaked to allow different user-input values quite easily.
	 */
	
	public void outputTable(String str, Map<Integer, Double> hm, int[] sizesToGenerate) {	
		String value1 = df.format(hm.get(sizesToGenerate[0]));
		String value2 = df.format(hm.get(sizesToGenerate[1]));
		String value3 = df.format(hm.get(sizesToGenerate[2]));
		String value4 = df.format(hm.get(sizesToGenerate[3]));
		String value5 = df.format(hm.get(sizesToGenerate[4]));
		String value6 = df.format(hm.get(sizesToGenerate[5]));
		String value7 = df.format(hm.get(sizesToGenerate[6]));
		String value8 = df.format(hm.get(sizesToGenerate[7]));
		String value9 = df.format(hm.get(sizesToGenerate[8]));
		String value10 = df.format(hm.get(sizesToGenerate[9]));
		String value11 = df.format(hm.get(sizesToGenerate[10]));
		String value12 = df.format(hm.get(sizesToGenerate[11]));
		String value13 = df.format(hm.get(sizesToGenerate[12]));
		
		
		//retrieve average benchmark values from map by retrieving them by key in order: 100, 250, 500, 750, 1000, 1250, 2500, 3750, 5000, 6750, 7500, 8750, 10000
		System.out.printf("| %-16s | %-8s | %-8s | %-8s | %-8s | %-8s | %-8s | %-8s | %-8s | %-8s | %-8s | %-8s | %-8s | %-8s |%n", 
				str, value1, value2, value3, value4, value5, value6, value7, value8, value9, value10, value11, value12, value13);
		
	}

}
