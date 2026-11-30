//Using Different Parameter .....

public class functionOverloading {
    //Fun to calculate sum of 2 number
    public static int sum (int a, int b){  //same function(sum)
        return a + b;
    }
    //Fun to calculate sum of 3 number
    public static int sum (int a, int b, int c){  //same function(sum)
        return a + b + c; 
    }
    public static void main(String args[]){
        System.out.println(sum(3, 5));   //function call 
        System.out.println(sum(8, 8, 9));
    }
    
}
