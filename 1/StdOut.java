public class StdOut{
	// print in same line
	public static void print(String s){
         	System.out.print(s);
	}
	// print in new line
	public static void println(String s){
         	System.out.println(s);
	}
	public static void printf(String format, Object... args) {
        System.out.printf(format, args);
    	}
	public static void println(int i) {
        System.out.println(i);
    	}
	public static void print(int i) {
        System.out.print(i);
    	}
	public static void print(char c){
	System.out.print(c);
	}
	public static void println(char c){
	System.out.println(c);
	}
        
	public static void main(String[] args){
	
	 	StdOut.print("hello world");	
		for(int i = 0 ; i <6 ; i++){
			StdOut.print(i);
	 	}
	
	}
}

