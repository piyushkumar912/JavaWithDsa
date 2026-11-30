public class FactorialOfNumberN {
    public static int factorial(int n){
        int f=1;
        for(int i = 1; i <= n; i++){
            f = f * i;
        }
        return f;  //factorial of n...
    }
    public static void main (String args[]){
       int f =  factorial(4);  //function call
       System.out.println(f);
    //    System.out.println(factorial(4));  //other method to call and print the value directly
    }
}
