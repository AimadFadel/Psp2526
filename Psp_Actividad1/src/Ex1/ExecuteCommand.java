package Ex1;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ExecuteCommand {
	
	public static void main(String[] args) throws IOException, InterruptedException {
		
		BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
		//jj
		System.out.println("Type your command");
		String comand = input.readLine();
		
		try {
			Runtime r = Runtime.getRuntime();
			Process p = r.exec(comand);
			
			int value = p.waitFor();
			
			if(value == 0) {
				System.out.println("Subprocess finished correctly.");
			}
			else {
				System.out.println("subprocess finished with errors");
			}
			System.out.println("Execution of ExecuteCommand completed.");
			
			
		}catch(IOException e) {
			System.out.println("I/O error.");
		}
	}

}
