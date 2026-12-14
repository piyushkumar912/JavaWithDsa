public class InvertedRotatetedHalfPyramid {
    public static void inverted_rotated_half_pyramid(int n){
        //Outer loop
        for(int i = 1; i <= n; i++){  // Isme line track kr rahe hai
            //Inner loop and Spaces
            for(int j = 1; j <= n-i; j++){    // Isme spaces track kr rahe hai
                System.out.print(" ");
            }
            //Stars
            for(int j = 1; j <= i; j++){     // Isme stars track kr ahe hai
                System.out.print("*");
            }
            System.out.println();
        }
    }
    public static void main(String[] args) {
        inverted_rotated_half_pyramid(5);
    }
}
