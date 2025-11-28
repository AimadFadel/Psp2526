package Ex3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;

public class ToCapitals {

	public static void main(String[] args) throws IOException {
		String line;
		BufferedReader input = new BufferedReader (new InputStreamReader (System.in) );
		PrintStream output = new PrintStream (System.out);
		
		while((line = input.readLine()) != null) {
			output.println(line.toUpperCase());
			output.flush();
		}

	}

}
