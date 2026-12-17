public class DiamondPattern {
    public static void Diamond_Pattern(int n){
        //Outer loop 1st Half
        for(int i = 1; i <= n; i++){
            //Inner loop(Space + Stars)
            //space
            for(int j = 1; j <= (n-i); j++){
                System.out.print(" ");
            }
            //stars
            for(int j = 1; j <= (2*i-1); j++){
                System.out.print("*");
            }
             System.out.println();
        }
        //Outer loop 2nd Half
           for(int i = n; i >= 1; i--){
            //Inner loop(Space + Stars)
            //space
            for(int j = 1; j <= (n-i); j++){
                System.out.print(" ");
            }
            //stars
            for(int j = 1; j <= (2*i-1); j++){
                System.out.print("*");
            }
             System.out.println();
        }
    }
    public static void main (String args[]){
        Diamond_Pattern(20);
    }
}
