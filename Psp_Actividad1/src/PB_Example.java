public class PB_Example {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			String[] dir = {"C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe"};
			ProcessBuilder pb = new ProcessBuilder(dir);
			Process p = pb.start();
			System.out.println("Chrome launched.");
		}
		
		catch (Exception e) {
			e.printStackTrace();
		}

	}

}