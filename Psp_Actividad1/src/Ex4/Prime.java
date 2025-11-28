package Ex4;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;

public class Prime {

	public static void main(String[] args) throws InterruptedException {
		String line;
		File dir = new File(".\\bin");
		ProcessBuilder pb = new ProcessBuilder("java","Unit1.ToCapitals");
		pb.directory(dir);
		
		try {
			Process child = pb.start();
			BufferedReader child_output = new BufferedReader (new InputStreamReader (child.getInputStream()));
			PrintStream child_input = new PrintStream (child.getOutputStream());
			BufferedReader parent_input = new BufferedReader(new InputStreamReader(System.in));
			
			System.out.print("Type an integer number: ");
			line = parent_input.readLine();
			int n = Integer.parseInt(line);
			if (n<1) throw new NumberFormatException();
			
			while ( (line=child_output.readLine())!= null ) {			
				System.out.println(line);
			}
			int v = child.waitFor();
			if (v==0) { 
				System.out.println("Terminating...");
				System.exit(0);
			}
			else {
				System.out.println("Something went wrong...");
			}
			
		}catch(IOException e) {
			System.out.println("Unexpected error during execution. Error is: " + e.getMessage());
		}catch(NumberFormatException n) {
			System.out.println("Invalid number format" );
		}catch (InterruptedException ie) {
			System.out.println("Interruption during execution. Error is: " + ie.getMessage());
		}

	}

}
