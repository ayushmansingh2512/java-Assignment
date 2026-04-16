import java.util.*;

class Inter2_Base {
	public void def1(){
		System.out.println("default method inside 1");
	}
}

interface inter2_intf {
	default void def1(){
		System.out.println("desajkhbnfdsgbnags ");
	}
} 

public class Inter2 extends Inter2_Base implements inter2_intf {
	@Override
	public void def1(){
		inter2_intf.super.def1();
	}
	public static void main(String[] args){
		Inter2 d = new Inter2();
		d.def1();
	}
}
