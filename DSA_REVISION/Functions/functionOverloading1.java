//Using Different DataType.....

public class functionOverloading1 {
    //Function usint int sum
    public static int sum(int a, int b){
        return a + b;
    }
    //Function using float sum
    public static float sum( float a, float b){
        return a + b;
    }
    public static void main (String args[]){
        System.out.println(sum(43, 33));
        System.out.println(sum(3.3f, 4.5f));
    }
}
