public class CallByValue {
    public static void swap(int a, int b){
        int temp = a;
        a = b;
        b = temp;
        System.out.println("a:" + a);
        System.out.println("b:" + b);
    }
    public static void main (String args[]){
        int a = 5;
        int b = 10;
        swap(a,b);

        System.out.println("Original a: " + a);
        System.out.println("Original b: " + b);
    }
}



// Important Concept:

// - Method ke andar a aur b ki values swap ho gayi.
// - Original a aur b change nahi hue.
// - Kyunki Java mein Call by Value hota hai, original variables ki copies method ko pass hoti hain.


// Java uses Call by Value.
// A copy of the actual variable is passed to the method.
// Swapping inside the method does not change original variables.