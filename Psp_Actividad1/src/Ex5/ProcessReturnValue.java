package Ex5;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintStream;

public class ProcessReturnValue {

	public static void main(String[] args) {
		
		File dir = new File(".\\bin"); 
		ProcessBuilder pb = new ProcessBuilder("java","Unit1.ReturnValue");
		pb.directory(dir);
		try {
			Process child = pb.start();
			int code = child.waitFor();
			
			if(code < 0) {
				throw new IOException();
			}
			else if(code == 0) {
				System.out.println(" Process terminated correctly.");
			}
			else if(code == 1) {
				System.out.println(" Process terminated with return value: " + code);
			}
		
			
		}catch (IOException e) {
			System.out.println("Unexpected error during execution. Error is: " + e.getMessage());
		} catch (InterruptedException e) {
            System.err.println("Process was interrupted.");
        }
	}

}
