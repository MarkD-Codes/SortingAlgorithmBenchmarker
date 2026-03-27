package ie.atu.sw;

//created a Sorterator interface to allow our BenchMarkTimer class to take a sorter-type method as an input parameter

public abstract interface ArraySorterator {	//every class that is an ArraySorterator needs to contain a "sorter()" method
	
	public int[] sorter (int[] inputArray);

}
