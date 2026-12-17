//Array creations

// public class ArraysCC {
//     public static void main(String args[]){
//         int marks[] = new int[50];
//         int number[] = {1,2,3};
//         System.out.println(marks[8]);
//         System.out.println(number[0]);
//         System.out.println(number[1]);
//         System.out.println(number[2]);

//         System.out.println(number.length);
//     }
// }




//input output and update

import java.util.*;
public class ArraysCC {
    public static void main(String args[]){
        int marks[] = new int [100];

        Scanner sc = new Scanner(System.in);
        // int phy;
        // phy = sc.nextInt();

        // for finding array length
        System.out.println("Length of array = " + marks.length);

        //Input

        marks[0] = sc.nextInt(); //phy
        marks[1] = sc.nextInt(); //chem
        marks[2] = sc.nextInt(); //math
       //Output

        System.out.println("phy: " + marks[0]);
        System.out.println("chem: " + marks[1]);
        System.out.println("math: " + marks[2]);

        //update

        // marks[2] = 100;
        // marks[2] = marks[2] + 2; //Sum
        // marks[2] = marks[2] - 4; //Minus
        // marks[2] = marks[2] * 4; //Multiply
        // marks[2] = marks[2] / 2; //Divide
        // System.out.println("math : " + marks[2]);
        
        //Finding percentage 
        int percentage = (marks[0] + marks[1] + marks[2]) / 3;
        System.out.println("percentage = " + percentage + "%");
    }
}