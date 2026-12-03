//Using Different DataType...

public class functionOverloading2 {
    //fun to calculate int sum 
    public static int sum (int a, int b){
        return a + b;
    }
    //fun to calculate float sum
    public static float sum(float a, float b){
        return a + b;
    }
    public static void main (String args[]){
        System.out.println(sum(4 , 6));
        System.out.println(sum(2.3f , 4.3f));
    }
}
