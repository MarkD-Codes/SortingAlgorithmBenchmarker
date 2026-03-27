package ie.atu.sw;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/*
 * Takes input Array specifying the sizes of random arrays to be generated.
 * It then stores those size:arrays in Map as key:value pairs 
 */
//

public class ArrayMapBuilder {
	RandomArrayGenerator rag = new RandomArrayGenerator(); //instance of RandomArrayGenerator declared
		
	public Map<Integer, int[]> arrayMapBuilder(int[] sizesToGenerate){	//method generates a map of arrays containing random numbers. map key is array.size
		//required number of arrays and array sizes are specified by a user-provided array of integers
		Map<Integer, int[]> hm = new HashMap<Integer, int[]>();
		for(int i : sizesToGenerate) {	//for each size of array
			hm.put(i, rag.randomArray(i));	//load a randomly generated one into the map
		}
		
		return hm;
	}

}
