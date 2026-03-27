package ie.atu.sw;

import java.text.DecimalFormat;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Benchmarker {

	// ArrayMapBuilder to generate a map containing size:array key:value pairs, with
	// each of the arrays a randomly generated one of size n
	ArrayMapBuilder amb = new ArrayMapBuilder();
	
	// Sorter classes instantiated
	BubbleSorter bs = new BubbleSorter();
	SelectionSorter ss = new SelectionSorter();
	InsertionSorter is = new InsertionSorter();
	QuickSorter qs = new QuickSorter();
	CountingSorter cs = new CountingSorter();
	
	//Bench mark timer instantiated
	BenchMarkTimer bmt = new BenchMarkTimer();
	
	//Java method to allow us to format doubles, specifying four decimal places in this case
	DecimalFormat df = new DecimalFormat("#.####");
	
	TableToConsoleWriter toConsole = new TableToConsoleWriter(); //outputs neatly formatted table of results for each set of benchmark tests

	public void benchmarkRunner(int[] sizesToGenerate) {	//array of array sizes as input
		System.out.println("Benchmarking Table Generating...");
		double noOfTests = 10.0; 		//number of test sorts to run per array size per sorting algorithm
		
		final Map<Integer, int[]> mapOfArrays = amb.arrayMapBuilder(sizesToGenerate);	//generates a map containing size:array pairs, each array containing randomly generated numbers
		
		Map<Integer, Double> bubbleSortResultsMap = new HashMap<Integer, Double>();	//maps for storing benchmarking test results, sizeOfArraySorted:avgTime
		Map<Integer, Double> selectSortResultsMap = new HashMap<Integer, Double>();
		Map<Integer, Double> insertSortResultsMap = new HashMap<Integer, Double>();
		Map<Integer, Double> quickSortResultsMap = new HashMap<Integer, Double>();
		Map<Integer, Double> countSortResultsMap = new HashMap<Integer, Double>();
		
		// for each array in mapOfArrays, we sort a copy of it, running this ten times for each sort method below
		mapOfArrays.forEach((k, v) -> {	//runs all benchmark tests for every array size
			
			//Bubble Sort Benchmarking
			double totalTimeBubSort = 0.00;
			for (int j = 0; j < 10; j++) {	//benchmark test ten times per algorithm
				int[] test1 = Arrays.copyOf(v, v.length);
				totalTimeBubSort = totalTimeBubSort + bmt.benchmarkTest(test1, bs);	//add up total time for ten tests per input size
			}
			double avgTimeBubSort = totalTimeBubSort / noOfTests;	//divide total time by no of tests
			bubbleSortResultsMap.put(k, avgTimeBubSort);	//load result into corresponding result map

			
			// Selection Sort Benchmarking
			double totalTimeSelSort = 0.00;
			for (int j = 0; j < 10; j++) {
				int[] test2 = Arrays.copyOf(v, v.length);
				totalTimeSelSort = totalTimeSelSort + bmt.benchmarkTest(test2, ss);
			}
			double avgTimeSelSort = totalTimeSelSort / noOfTests;
			selectSortResultsMap.put(k, avgTimeSelSort);
			

			
			// Insertion Sort Benchmarking
			double totalTimeInsSort = 0.00;
			for (int j = 0; j < 10; j++) {
				int[] test3 = Arrays.copyOf(v, v.length);
				totalTimeInsSort = totalTimeInsSort + bmt.benchmarkTest(test3, is);
			}
			double avgTimeInsSort = totalTimeInsSort / noOfTests;
			insertSortResultsMap.put(k, avgTimeInsSort);
			
			
			// Quick Sort Benchmarking
			double totalTimeQuickSort = 0.00;
			for (int j = 0; j < 10; j++) {
				int[] test4 = Arrays.copyOf(v, v.length);
				totalTimeQuickSort = totalTimeQuickSort + bmt.benchmarkTest(test4, qs);
			}
			double avgTimeQuickSort = totalTimeQuickSort / noOfTests;
			quickSortResultsMap.put(k, avgTimeQuickSort);
			
			
			// Counting Sort Benchmarking
			double totalTimeCountSort = 0.00;
			for (int j = 0; j < 10; j++) {
				int[] test5 = Arrays.copyOf(v, v.length);
				totalTimeCountSort = totalTimeCountSort + bmt.benchmarkTest(test5, cs);
			}
			double avgTimeCountSort = totalTimeCountSort / noOfTests;
			countSortResultsMap.put(k, avgTimeCountSort);
			//System.out.println("Counting Sort " + k + ": " + df.format(avgTimeCountSort));

		});
		
		//Output top row of table
		System.out.println(ConsoleColour.YELLOW);
		System.out.printf("| %-16s | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d | %-8d |%n", 
				"Size: ", 100, 250, 500, 750, 1000, 1250, 2500, 3750, 5000, 6750, 7500, 8750, 10000);
		System.out.printf("|--%146s--|%n", "-----------------------------------------------------------------------------------------------------------------------------"
				+ "--------------------------------");
		
		//Then output each row, containing the average times for each sorting algorithm
		System.out.println(ConsoleColour. BLUE_BOLD_BRIGHT);
		toConsole.outputTable("Bubble Sort: ", bubbleSortResultsMap, sizesToGenerate);
		toConsole.outputTable("Select Sort: ", selectSortResultsMap, sizesToGenerate);
		toConsole.outputTable("Insertion Sort: ", insertSortResultsMap, sizesToGenerate);
		toConsole.outputTable("Quick Sort: ", quickSortResultsMap, sizesToGenerate);
		toConsole.outputTable("Counting Sort: ", countSortResultsMap, sizesToGenerate);
		System.out.println(".");
		System.out.println(".");
		System.out.print(ConsoleColour.BLACK_BOLD_BRIGHT);

	}

}
