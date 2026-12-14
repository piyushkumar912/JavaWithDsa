public class InvertedHalfPyramidWithNumber {
    public static void inverted_rotated_half_pyramid_number(int n){
        //Outer loop
        for(int i = 1; i <= n; i++){
            //Inner loop
            for(int j = 1; j <= n-i+1; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        inverted_rotated_half_pyramid_number(5);
    }
}
