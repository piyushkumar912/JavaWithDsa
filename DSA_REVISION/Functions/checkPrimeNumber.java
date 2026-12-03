// public class checkPrimeNumber {
//     public static boolean isPrime(int n){
//         boolean isPrime = true;
//         for(int i = 2; i<= n-1; i++){
//             if(n % i == 0){  // Completely dividing
//                 isPrime = false;
//                 break;
//             }
//         }
//         return isPrime;
//     }
//     public static void main (String args[]){
//         System.out.println(isPrime(7));
//         System.out.println(isPrime(8));
//     }
// }


//OTRHER METHOD 

// public class checkPrimeNumber {
//     public static boolean isPrime(int n){
//         for(int i = 2; i<= n-1; i++){
//             if(n % i == 0){  // Completely dividing
//                 return false;
//             }
//         }
//         return true;
//     }
//     public static void main (String args[]){
//         System.out.println(isPrime(7));
//     }
// }





//OPTIMIZED METHOD FOR CHECK PRIME NUMBER 

// public class checkPrimeNumber{

//     public static boolean isPrime(int n){
//         if(n == 2){
//             return true;
//         }
//         if (n < 2) {
//             return false;
//         }

//         for(int i = 2; i <= Math.sqrt(n); i++){  //Optimized loop
//             if(n % i == 0){
//                 return false;
//             }
//         }
//         return true;
//     }
//     public static void main(String args []){
//         System.out.println(isPrime(5));
//     }
// }



//CHECK ALL PRIME IN A RANGE...(n = 10)

public class checkPrimeNumber{
     public static boolean isPrime(int n){
        if(n == 2){
            return true;
        }
        if (n < 2) {
            return false;
        }

        for(int i = 2; i <= Math.sqrt(n); i++){  //Optimized loop
            if(n % i == 0){
                return false;
            }
        }
        return true;
    }

    
    public  static  void  primesInRange(int n ){
        for(int i = 2; i <= n; i++){
            if(isPrime(i)){  //true
                System.out.println(i + " ");
            }
        }
        System.out.println();
    }
    public static void main (String args[]){
        primesInRange(20);  // 2 to 20

    }

}