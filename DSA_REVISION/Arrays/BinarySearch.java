public class BinarySearch {
    public static int binarySearch(int numbers [], int key){
        int start = 0, end = numbers.length-1;

        while(start <= end){
            int mid = (start + end) / 2;

            //comprasion
            if(numbers[mid] == key){
                return mid;
            }
            if(numbers[mid] < key){  //Rigth or 2nd Half
                start = mid+1;
            }
            else{                   //Left or 1st Half
                end = mid-1;
            }
        }
        return -1;
    }
    public static void main (String args[]){
        int numbers[] = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20};
        int key = 10;
        System.out.println("index for key is: " + binarySearch(numbers, key));
    }
}
