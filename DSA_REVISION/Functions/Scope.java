//Scope Method..


// public class Scope {
//     public static void main (String args[]){
//         // System.out.println(s);  //Define se phle assign krne pr Error dega so its not work
//         int s = 40;  
//         System.out.println(s);   //Define ke baad assign krne pr code perfectly execute ho jayega
//     }
// }




//Block Scope..


public class Scope{
    public static void main (String args[]){
        int p = 60;
        {
            int s  = 20;
            System.out.println(s);   //Block Scope OR Block Code
            System.out.println(p);
        }
        // System.out.println(s);     //Error bcoz it is Block code only assign in the Block
        System.out.println(p);  //Function Scope Code it is assign anywhere
    }
}