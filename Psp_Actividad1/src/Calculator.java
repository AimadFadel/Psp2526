import java.io.IOException;

public class Calculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Create a ProcessBuilder to execute the system calculator
		ProcessBuilder pb;

		// Suppose we are working on Windows, so command is "calc"
		pb = new ProcessBuilder("calc");
		
		try {
			// Start the process
			pb.start();
			System.out.println("Calculator launched.");
		} 
		
		catch (IOException e) {
			// Catch any exception
			System.out.println("Error while launching calculator: " + e.getMessage());
		}

	}

}