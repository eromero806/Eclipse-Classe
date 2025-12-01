
public class Text extends Thread{

	String nom;
	
	public Text(String nom) {
		super("Demo thread");
		this.nom = nom;
	}

	
	
	public void run() {
		for (int i = 0;i < 3000; i++) {
			System.out.println(i + " "+ nom);
		}
		System.out.println("Finalitzant " + nom);
		
	}
	
	
}
