import java.io.*;

public class Parent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String line; // string to control the communication
		File dir = new File(".\\bin"); // Directory of child process
		ProcessBuilder pb = new ProcessBuilder("java","Child"); // we specify the type of file, java, and name, Child
		pb.directory(dir); // directory for process builder
		pb.redirectErrorStream(true); // activate error stream
		
		try {
			Process child = pb.start(); // start child process
			BufferedReader child_output = new BufferedReader(new InputStreamReader(child.getInputStream())); // configure child output
			System.out.print("Father:\n\t- Hello, I am your father. \n");
			while ( (line = child_output.readLine()) != null )
				System.out.println(line);
		}
		
		catch (IOException e) {
			System.err.println("I/O error: " + e.toString());
			System.exit(-1);
		}

	}

}
