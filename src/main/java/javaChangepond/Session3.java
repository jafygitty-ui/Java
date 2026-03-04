package javaChangepond;
import java.util.*;
public class Session3 {
             private int empid;
             private String empname;
             private float empsalary;
             public Session3() {
            	 
            	 empid=111;
            	 empname="JAFFRIN";
            	 empsalary=20200.90f;
                  System.out.println("empName:"+empname+" EmpID:"+empid+" Empsalkary:"+empsalary);           	 
            	 
             }
             public Session3(int id,String name,float salary) {
            	 
            	 empid=id;
                 empname=name;
                 empsalary=salary;
                 System.out.println("empName:"+empname+" EmpID:"+empid+" Empsalkary:"+empsalary); 
             }
             
	public static void main(String[] args) {
	Scanner read=new Scanner(System.in);
	int pid=read.nextInt();
	String pname=read.next();
	float psalary=read.nextFloat();
	Session3 ab=new Session3();
	Session3 ac=new Session3(pid,pname,psalary);
	
	
	
	
	
	
	
	
	
	
	
	read.close();
	}

}
