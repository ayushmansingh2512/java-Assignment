interface Int1 {
	public int display(int x , int y);
} 

public class MaxMin{
	public static void main(String[] args){
		Int1 max = (a,b) -> {
			if(a>b){
				return a;
			}
			else {
				return b;
			}
		};
		int num = max.display(19,32);
		System.out.println(num);
		
	}
}
