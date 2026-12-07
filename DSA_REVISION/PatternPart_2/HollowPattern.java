// Hollow Pattern

public class HollowPattern {
    public static void hollow_rectangle(int totRows, int totCols){
        //outer loop -- rows
        for(int i = 1; i <= totRows; i++){
            //inner loop -- columns
            for(int j = 1; j<= totCols; j++){
                //cell -- (i,j)
                if(i == 1 || i == totRows || j == 1 || j == totCols){
                    //Boundary cells
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
    public static void main (String args[]){
        hollow_rectangle(6,7);
    }
}
