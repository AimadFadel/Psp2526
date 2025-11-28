public class Runtime_Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			String[] cmdArray = new String[2];
			cmdArray[0] = "notepad.exe";
			cmdArray[1] = "runtime_example.txt";
			System.out.println("Executing notepad.exe");
			Runtime r = Runtime.getRuntime();
			Process p = r.exec(cmdArray);
			// Process p = Runtime.getRuntime().exec(cmdArray);
			System.out.println("Finishing...");
		}
		
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}