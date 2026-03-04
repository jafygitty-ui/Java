package javaChangepond;
public class Changepond3{
	int DD;
	int MM;
	int YY;
	
	public void SetDD(int D) {
		DD=D;
	}
	public int GetDD() {
		return DD;
	}
	public int getMM() {
		return MM;
	}
	public void setMM(int mM) {
		MM = mM;
	}
	public int getYY() {
		return YY;
	}
	public void setYY(int yY) {
		YY = yY;
	}
	public static void main(String args[])
	{
		Changepond3 aa=new Changepond3();
		aa.SetDD(27);
		aa.setMM(2);
		aa.setYY(2026);
		System.out.println(aa.GetDD());
		System.out.println(aa.getMM());
		System.out.println(aa.getYY());
		
		
	}
	
		}