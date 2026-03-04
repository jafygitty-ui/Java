package javaChangepond;
public class Changepond2{
       int dd,mm,yy;
       public void initDate() {
    	   
    	   dd=mm=yy=1;
       }
	public void setDate(int d,int m,int y) {
	      
		dd=d;
		mm=m;
		yy=y;
		
	}
	public void showDate() {
		System.out.println("DATE:"+dd+"-"+mm+"-"+yy);
	}

	public static void main (String args[]) {
		Changepond2 obj=new Changepond2();
		obj.initDate();
		obj.showDate();
		obj.setDate(26,2,2026);
		obj.showDate();
		
		
		
		
	}}
