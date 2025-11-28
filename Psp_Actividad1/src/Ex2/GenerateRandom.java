package Ex2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.Random;

public class GenerateRandom {

	public static void main(String[] args) throws IOException {
		
		BufferedReader input = new BufferedReader (new InputStreamReader (System.in) ); // standard input for child
		PrintStream output = new PrintStream (System.out); // standard output for child
		
		while (input.readLine() != null) { // while reading something
			Random r = new Random();
			int n = r.nextInt(11); // random in the range 0-10
			output.println(n); // print random number
			output.flush(); // clear output buffer
		}

	}

}
