interface Cal{
	int calculate(int x , int y);
}

public class Calculator{
	public static void main(String[] args){
	// method using java Lambda function
	Cal add = (a,b) -> a + b;
	Cal sub = (a,b) -> a - b;
	Cal div = (a,b) -> a / b;
	Cal multipy = (a,b) -> a * b;

	// storing the value 
	int f = add.calculate(100,321);
	int g = sub.calculate(43,43);
	int h = div.calculate(43,43);
	int i = multipy.calculate(43,43);
	
	System.out.println(f + " " + i + " " + h + " " + g);
	}
}
