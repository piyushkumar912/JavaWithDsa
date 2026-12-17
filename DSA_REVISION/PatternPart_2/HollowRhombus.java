public class HollowRhombus {
    public static void Hollow_Rhombus(int n ){
        //Outer loop
        for(int i = 1; i <= n; i++){
            //Inner loop (spaces and Boundary rectangle)
            //Spaces
            for(int j = 1; j <= (n-i); j++){
                System.out.print(" ");
            }
            //Boundary Rectangle
            for(int j = 1; j <= n; j++){
                if(i == 1 || i == n || j == 1 || j == n){  //Boundary Stars
                    System.out.print("*");
                }
                else{                                     //Internal Spaces
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main (String args[]){
        Hollow_Rhombus(20);
    }
}
