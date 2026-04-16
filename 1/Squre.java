interface MultiOperation{
	public int display(int x);
}

public class Squre{
	public static void main(String[] args){
		MultiOperation mn = (a) -> a*a;
		int a = mn.display(4);
		System.out.println(a);
	}
}
