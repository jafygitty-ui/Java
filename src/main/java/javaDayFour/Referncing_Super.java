package javaDayFour;

public class Referncing_Super {

	private static int s=10;
	public int k;
	public Referncing_Super() {
		
		System.out.println("HI");
		
		
		
	}
	public Referncing_Super(int k) 
	{
		this.k=k;
		
		
		
		
	}
	public int Ret()
	{
		return k;
	}	
	public static void main(String args[]) {
	Referncing_Super a=new Referncing_Super();
	Referncing_Super b=new Referncing_Super(s);
	System.out.println(b.Ret());
		
		
		
	}
	}
