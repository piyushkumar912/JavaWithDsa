public class SolidRhombus {
    public static void Solid_Rhombus(int n){
        //Outer loop
        for(int i = 1; i <= n; i++){
            //Inner loop(stars and spaces)
            //For spaces
            for(int j = 1; j<= n-i; j++){
                System.out.print(" ");
            }
             //For stars
            for(int j = 1; j <= n; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main (String args[]){
        Solid_Rhombus(30);
    }
}
