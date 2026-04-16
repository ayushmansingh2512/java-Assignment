interface Add{
	int addition(int a , int b);
}
interface Printing{
	String print();
}
public class Lamda{
	public static void main(String[] args){
	Add add = (a,b) -> a+b;
	int result = add.addition(10,20);
	System.out.println("Sum: " + result);
	Printing p = () -> {
		return "Hello world";
	};
	System.out.print (p.print());
	}
}
