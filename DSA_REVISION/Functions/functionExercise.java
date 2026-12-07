// Question 1 : Write a Java method to compute the average of three numbers.. 

// import java.util.Scanner;

// public class functionExercise {
//     public static void main (String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Input the first number: ");
//         double x = sc.nextDouble();
//         System.out.print("Input the second number: ");
//         double y = sc.nextDouble();
//         System.out.print("Input the third number: ");
//         double z = sc.nextDouble();
//         System.out.print("The average value is" + average(x,y,z)+"\n" );
//     }
//     public static double average(double x , double y, double z){
//         return (x + y + z) / 3;
//     }
// }


// Question 2 : Write a method named isEven that accepts an int argument. The method 
// should return true if the argument is even, or false otherwise. Also write a program to test 
// your method. 

// import java.util.*;

// public class functionExercise{
//     public static void main (String args[]){
//         Scanner sc  = new Scanner(System.in);
//         int num;
//         System.out.println("Enter an Integer: ");
//         num = sc.nextInt();

//         if(isEven(num)){
//             System.out.println("Number is Even");
//         }
//         else{
//             System.out.println("number is Odd");
//         }
//     }

//     public static boolean isEven(int number){
//         if(number % 2 == 0){
//             return true;
//         }
//         else{
//             return false;
//         }
//     }
// }



// Question 3 : Write a Java program to check if a number is a palindrome in Java? ( 121 is 
// a palindrome, 321 is not) 
// A number is called a palindrome if the number is equal to the reverse of a number e.g., 121 is 
// a palindrome because the reverse of 121 is 121 itself. On the other hand, 321 is not a 
// palindrome because the reverse of 321 is 123, which is not equal to 321.



// import java.util.*;

// public class functionExercise{
//     public static void main (String args[]){
//         System.out.println("Please Enter a Number: ");
//         Scanner sc = new Scanner(System.in);
//         int palindrome = sc.nextInt();

//         if(isPalindrome(palindrome)){
//             System.out.println("Number: " + palindrome + " is a Palindrome");
//         }
//         else{
//             System.out.println("Number: " + palindrome + " is not Pallindrome");
//         }
//     }
//     public static boolean isPalindrome(int number){
//         int palindrome = number; //copied number into variables 
//         int reverse = 0;

//         while(palindrome != 0){
//             int remainder = palindrome % 10;
//             reverse = reverse * 10 + remainder;
//             palindrome = palindrome / 10;
//         }
//         // if original and the reverse of number is equal means 
//        // number is palindrome in Java  
//        if(number == reverse){
//         return true;
//        }
//        else{
//         return false;
//        }
//     }
// }



// Question 5:
// Write a Java method to compute the sum of the digits in an integer. 
// (Hint : Approach this question in the following way : 
// a. Take a variable sum = 0 
// b. Find the last digit of the number 
// c. Add it to the sum 
// d. Repeat a & b until the number becomes 0 )

import java.util.*;
public class functionExercise{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Input an Integer: ");
        int digits = sc.nextInt();
        System.out.println("The Sum is " + sumDigits(digits));
    }

    public static int sumDigits(int n){
        int sumOfDigits = 0;
        while(n > 0){
            int lastDigit = n % 10;
            sumOfDigits += lastDigit;
            n /= 10;
        }
        return sumOfDigits;
    }
}