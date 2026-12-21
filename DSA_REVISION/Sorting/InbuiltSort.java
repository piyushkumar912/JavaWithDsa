import java.util.Arrays;
public class InbuiltSort {

    public static void printArr(int arr[]){
        for(int i = 0; i<arr.length; i++){
            System.out.print((arr[i]) + " ");
        }
        System.out.println();
    }
    public static void main(String args[]){
        int arr[] = {5,4,1,3,2};
        // Arrays.sort(arr);    //all element ko sort aise krte hai
        Arrays.sort(arr,0,3);  //for jitne element tk sort krne h uske starting index and ending index le lete hai... 
        printArr(arr);
    }
}





//For Descending Order...


// import java.util.Arrays;
// import java.util.Collections;
// public class InbuiltSort {

//     public static void printArr(Integer arr[]){
//         for(int i = 0; i<arr.length; i++){
//             System.out.print((arr[i]) + " ");
//         }
//         System.out.println();
//     }
//     public static void main(String args[]){
//         Integer arr[] = {5,4,1,3,2};
//         //  Arrays.sort(arr,Collections.reverseOrder());    //All element ko sort aise krte hai
//         Arrays.sort(arr,0,3, Collections.reverseOrder());  //for jitne element tk sort krne h uske starting index and ending index le lete hai... 
//         printArr(arr);
//     }
// }
