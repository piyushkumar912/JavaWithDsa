public class ProductOfAB {
    public static int Multiply(int a, int b){
        int product = a * b;
        return product;
    }
    public static void main(String args[]){
        int a  = 50;
        int b  = 60;
        int product = Multiply(a,b);    // Function call
        System.out.println(product);
        product = Multiply(5,8);  // Function call
        System.out.println(product);
    }
}


// Multiply(a, b) → Method call.
// return product; → Product ki value wapas bhejta hai.
// int product = Multiply(a, b); → Returned value ko product variable mein store karta hai.