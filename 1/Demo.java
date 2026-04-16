import java.util.*;
interface Compare{
     public int show(int a , int b);
}

class Demo{
    public static void main(String[] args){
        Compare max = (a,b) -> Math.max(a,b);
            //if(a>b){
              //  return a; 
            //}
            //else{
            //    return b;
          //  }
        //};
        int result = max.show(23,12);
        System.out.println(result);
    }
}
