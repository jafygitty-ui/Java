package javaDay5;

public class Interface extends Object implements Cloneable {
private int rn;
private String nm;

public Interface() {}
public Interface (int rn,String nm) {
	super();
	this.rn=rn;
	this.nm=nm;
	
}
@Override
public String toString() {
	return "Student [rn-" + rn + ", nm-"+ nm + "] ";
	
	
}
public static void main (String args[]) throws CloneNotSupportedException  
{
	Interface s1=new Interface(1,"RAHUL");
    Interface s2= (Interface)s1.clone();
	System.out.println(s2);
}
}
