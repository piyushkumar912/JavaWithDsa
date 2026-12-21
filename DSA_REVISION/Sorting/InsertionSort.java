public class InsertionSort {
    public static void Insertion_Sort(int arr[]){
        for(int i = 1; i<arr.length; i++){
            int curr = arr[i];
            int prev = i-1;
            //Finding out the correct Pos to insert
            while(prev>=0 && arr[prev] > curr){
                arr[prev+1] = arr[prev];
                prev--;
            }
            //insertion
            arr[prev+1] = curr;
        }

    }
    public static void printArr(int arr[]){
        for(int i = 0; i<arr.length; i++){
            System.out.print((arr[i]) + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int arr[] = {5,4,1,3,2};
        Insertion_Sort(arr);
        printArr(arr);
    }
}


//For Descending order

// public class InsertionSort {
//     public static void Insertion_Sort(int arr[]){
//         for(int i = 1; i<arr.length; i++){
//             int curr = arr[i];
//             int prev = i-1;
//             //Finding out the correct Pos to insert
//             while(prev>=0 && arr[prev] < curr){
//                 arr[prev+1] = arr[prev];
//                 prev--;
//             }
//             //insertion
//             arr[prev+1] = curr;
//         }

//     }
//     public static void printArr(int arr[]){
//         for(int i = 0; i<arr.length; i++){
//             System.out.print((arr[i]) + " ");
//         }
//         System.out.println();
//     }
//     public static void main(String[] args) {
//         int arr[] = {5,4,1,3,2};
//         Insertion_Sort(arr);
//         printArr(arr);
//     }
// }
