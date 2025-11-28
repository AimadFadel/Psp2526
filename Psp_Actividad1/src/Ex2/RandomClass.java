package Ex2;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;

public class RandomClass {

	public static void main(String[] args) {
		String line; // for reading parent parent input and child input
		File dir = new File(".\\bin"); // directory of GenerateRandom.java
		ProcessBuilder pb = new ProcessBuilder("java","Unit1.GenerateRandom");
		pb.directory(dir); //directory for process
		
		try {
			Process child = pb.start(); // child started
			
			// Setting communications
			BufferedReader child_output = new BufferedReader (new InputStreamReader (child.getInputStream())); 
			// reading the input from child
			PrintStream child_input = new PrintStream (child.getOutputStream()); // sending info to child
			BufferedReader parent_input = new BufferedReader(new InputStreamReader(System.in)); 
			// input parent through keyboard
			
			// Starting the communication
			System.out.print("Type something: ");
			line = parent_input.readLine();
			
			while ( !line.equals("end") ) {
				child_input.println(line); // child does not need any data
				child_input.flush(); // clear buffer
				if ( ( line = child_output.readLine() ) != null ) {
					System.out.println(line);
				}
				System.out.print("Type something: ");
				line = parent_input.readLine();
			}
			child.destroy();
			System.out.println("Terminating...");
		}
		
		catch (IOException e) {
			System.out.println("Unexpected error during execution. Error is: " + e.getMessage());
		}

	}

}
