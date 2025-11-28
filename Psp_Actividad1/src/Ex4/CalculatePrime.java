package Ex4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;

public class CalculatePrime {

	public static void main(String[] args) throws IOException {
		int number; 
		String line;
		BufferedReader input = new BufferedReader (new InputStreamReader (System.in) );
		PrintStream output = new PrintStream (System.out);
		
		
		if((line = input.readLine()) != null) {
			number = Integer.parseInt(line);
			
			if(divisor(number)<=2) {
				output.println("Number " + number + " is prime.");
				output.flush();
			}
			else {
				output.println(" Prime numbers less than "+number+" are:");
				output.flush();
				for (int i = number-1; i>0; i--) {
					if ( divisor(i) <= 2 ) {
						output.println(i); 
						output.flush();
					}
				}

			}
		}
	}
	
	private static int divisor (int n) {
		int c=1;
		for (int i = n; i > 1; i--)
			if (n % i ==0) c++;
		return c;
	}

}
