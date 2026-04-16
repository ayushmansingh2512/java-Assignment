interface MathUtil{
	public static int add (int a, int b){
		return a+b;
	} 
	public static int findMax(int a,int b){
		if(a>b){
			return a;
		}
		else{
			return b;
		}
	}
	public static boolean isEven(int n){
		return n%2== 0;
	}
}
