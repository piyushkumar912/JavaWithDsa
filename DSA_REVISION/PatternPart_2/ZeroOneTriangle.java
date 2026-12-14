public class ZeroOneTriangle {
    public static void Zero_One_Triangle(int n){
        //Outer Loop
        for(int i = 1; i <= n; i++){
            //Inner Loop
            for(int j = 1; j <= i; j++){
                if((i+j) % 2 == 0){  // for 1 print
                    System.out.print("1");
                }
                else{                // for 0 print
                    System.out.print("0");
                }
            }
            System.out.println();
        }
    }
    public static void main (String args[]){
        Zero_One_Triangle(100);
    }
}
