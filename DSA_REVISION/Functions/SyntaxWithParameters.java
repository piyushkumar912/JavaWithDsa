import java.util.Scanner;

public class SyntaxWithParameters {  //input type of the code
    public static int CalculateSum(int num1, int num2){    //Partameters or formal parameters
        int sum = num1 + num2;
        return sum;
    }
    public static int CalculateSubtract(int num1,int num2){
        int sub = num1 - num2;
        return sub;
    }
    public static int CalculateMultiply(int num1, int num2){
        int mul = num1 * num2;
        return mul;
    }
    public static int CalculateDivision(int num1, int num2){
        int div = num1 / num2;
        return div;
    }
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = CalculateSum(a,b);       //Function call 
        int sub = CalculateSubtract(a,b);  //Arguments or Actual Parameters
        int mul = CalculateMultiply(a,b);
        int div = CalculateDivision(a,b);
        System.out.println("sum is :"+ sum);
        System.out.println("sub is :"+ sub);
        System.out.println("mul is :"+ mul);
        System.out.println("div is :"+ div);
    }
}
