package javaDayFour;

public class Inheritance extends Parent {

public Inheritance() {
	System.out.print("in default constructor of INHERITANCE");
	}	
public Inheritance(int no) {
	super(100);
	System.out.println("IN param Constructor ");

	
}
public static void mian (String args[]) {
  Parent fir=new Parent();
  fir.GetNumber();
  Parent Sec=new Parent(200);
  Sec.GetNumber();
  System.out.println("_________________");
  Inheritance firs=new Inheritance();
  firs.GetNumber();
  Inheritance Seco=new Inheritance(20);
  Seco.GetNumber();	
}	}
