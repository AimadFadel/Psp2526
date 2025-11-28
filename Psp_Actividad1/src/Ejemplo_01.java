import entrada.Teclado;

public class Ejemplo_01 {
	
	public static void main(String[] args)  {
		String pro = "calc";
		ProcessBuilder pb = new ProcessBuilder(pro);
		try {
			Process p = pb.start();
			System.out.println("ur welcome sir....");
			
		}catch(Exception e) {
			e.printStackTrace();
		
		
	}

}
}
