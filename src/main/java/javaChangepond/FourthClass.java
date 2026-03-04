package javaChangepond;

public class FourthClass {
String Name;

	public String getName() {
	return Name;
}

public void setName(String name) {
	if(name.length()>10)
	Name = name.substring(0,10);
	else
    Name=name;
}

	public static void main(String[] args) {
		FourthClass f=new FourthClass();
	    f.setName("JAFFRIN FARHAN C");
	    System.out.println(f.getName());

	}

}
