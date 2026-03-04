package javaChangepond;

public class Assignment {
       String name;
       int age;
       public Assignment() {
    	   age=18;
       }
       public Assignment(String name,int age) {
    	   this.name=name;
    	   this.age=age;
    	   
       }
       public void Show() {
    	   System.out.println("NAME:"+name+" age:"+age);
       }
	public static void main(String[] args) {
          Assignment first=new Assignment();
         first.Show();
         Assignment Second=new Assignment("Jaffrin",26);
         Second.Show();

	}

}
