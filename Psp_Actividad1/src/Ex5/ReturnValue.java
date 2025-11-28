package Ex5;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;
import java.util.Random;

public class ReturnValue {

	public static void main(String[] args) throws IOException {
		
		
			Random rand = new Random();
			int number = rand.nextInt(-1,2);
			System.exit(number);
		

	}

}
