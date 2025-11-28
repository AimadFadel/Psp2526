package Ex3;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;

public class Capitals {

	public static void main(String[] args) {
		String line;
		File dir = new File(".\\bin");
		ProcessBuilder pb = new ProcessBuilder("java","Unit1.ToCapitals");
		pb.directory(dir);
		
		try {
			Process child = pb.start();
			BufferedReader child_output = new BufferedReader (new InputStreamReader (child.getInputStream()));
			PrintStream child_input = new PrintStream (child.getOutputStream());
			BufferedReader parent_input = new BufferedReader(new InputStreamReader(System.in));
			
			System.out.print("Type something: ");
			line = parent_input.readLine();
			while(!line.equals("end")) {
				child_input.println(line); 
				child_input.flush(); 
				if ( ( line = child_output.readLine() ) != null ) {
					System.out.println(line);
				}
				System.out.print("Type something: ");
				line = parent_input.readLine();
			}
			child.destroy();
			System.out.println("Terminating...");
			
		}catch(IOException e) {
			System.out.println("Unexpected error during execution. Error is: " + e.getMessage());
		}

	}

}
