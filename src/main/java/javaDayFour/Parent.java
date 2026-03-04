package javaDayFour;

public class Parent {
private int no;
public Parent() {
	
	System.out.println("Default Constructor of parent");
      
}

public Parent(int no) {
	System.out.println("In Param Constructor Param");
    this.no=no; 
}
public int GetNumber() {
	return no;
}
public static void main (String args[]) {
	Parent fir=new Parent();
	fir.GetNumber();
	Parent sec=new Parent(10);
	sec.GetNumber();
	System.out.println("_____________");
	Parent first=new Inheritance();
	first.GetNumber();
}
}
