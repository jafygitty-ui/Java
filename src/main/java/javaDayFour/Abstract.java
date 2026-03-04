package javaDayFour;

public  class Abstract {

public int arangement;
public int maxi;
	public Abstract() {
		
		arangement=maxi=50;
		
		
	}
	public Abstract(int arangement,int maxi)
	{
		this.arangement=arangement;
		this.maxi=maxi;
	}
	public int [] ret() {
		
		return new int[] {arangement,maxi};
		
		
	}
	
}
