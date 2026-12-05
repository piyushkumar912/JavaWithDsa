public class DecimalToBinary {
    public static void decToBin(int n ){
        int myNum = n;
        int pow = 0;
        int binNum = 0;
        while (n > 0) {
            int rem = n % 2;  //Yaha pr remainder find ho rha h 
            binNum = binNum + (rem * (int)Math.pow(10,pow)); //Yaha pr actual me binary number ko find kr rahae hai...(Final Answer)
            pow++;  //Yaha pr power ko bdha rhe hai
            n = n / 2; //Yaha pr quotient find kr rahe hai
    }
    System.out.println("binary form of" + myNum + " = " + binNum);
}
public static  void main (String args[]){
    decToBin(7);
    }
}