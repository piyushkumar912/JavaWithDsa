public class FloydsTriangle {
    public static void floyds_triangle(int n){
        int counter = 1;
        //Outer loop
        for(int i = 1; i <= n; i++){   // line track kr raha h
            //Inner loop
            for(int j = 1; j <= i; j++){  // counter ko track kr raha h
                System.out.print(counter + " ");
                counter++;
            }
            System.out.println();
        }
    }
    public static void main(String args[]){
        floyds_triangle(4);
    }
}
