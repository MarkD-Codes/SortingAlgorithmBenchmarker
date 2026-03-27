package ie.atu.sw;

import static java.lang.System.out;

import java.util.Scanner;

public class Menu {
	private Scanner s; //Scanner to take user input
	private boolean keepRunning = true; //boolean to govern programme behaviour
	private UserInputChecker ic = new UserInputChecker(); //checker to verify that user input is valid
	private Benchmarker bm = new Benchmarker(); //declaring an instance of the Benchmarker class
	private int[] sizesToGenerate = {100, 250, 500, 750, 1000, 1250, 2500, 3750, 5000, 6750, 7500, 8750, 10000};//Array sizes to be generated for Benchmarking tests
	
	public Menu() {
		s = new Scanner(System.in);
	}

	// Prints the Main Menu display to the command line.
	private void MainMenu() {
		System.out.println(ConsoleColour.YELLOW); 
		System.out.println("************************************************************");
		System.out.println("*     ATU - Dept. of Computer Science & Applied Physics    *");
		System.out.println("*                                                          *");
		System.out.println("*     			Benchmarking Sorting Algorithms		       *");
		System.out.println("*                                                          *");
		System.out.println("************************************************************");
		System.out.println("(1) Run the Benchmarking Programming. Results will print to the console.");
		System.out.println("(2) Quit the Programme");
		System.out.println("");
		System.out.print(ConsoleColour.BLACK_BOLD_BRIGHT);
		System.out.print("Select Option [1 or 2]>");
		System.out.println();
	}
	
	
	public void start() {	//starts the main menu and waits for user input

		while (keepRunning) {
			MainMenu();
			int choice = ic.InputChecker(s.next());// checks that user input is valid and returns valid int

			switch (choice) {
			case 1 -> {bm.benchmarkRunner(sizesToGenerate);		//run the benchmark test
						out.println("Type any key and hit <ENTER> to display the Main menu again.");
						s.next();
				}
			case 2 -> quit();
			default -> out.println("[Error] Invalid Selection");
			}
		}
	}
	
	private void quit() {		//changes keepRunning to false and winds down the programme
		System.out.println("Quitting Programme...");
		keepRunning = false;
	}

}
