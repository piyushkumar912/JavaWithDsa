public class ReverseAnArray {
    public static void ReverseArray(int numbers[]){
        int first = 0, last = numbers.length-1;

        //SWAP First and Last
        while( first < last){
            int temp = numbers[last];
            numbers[last] = numbers[first];
            numbers[first] = temp;
            first++;
            last--;
        }
    }

    public static void main(String args[]){
        int numbers[] = {2, 4, 6, 8, 10};
        ReverseArray(numbers); //function call
        
       //print Array
        for(int i = 0; i<numbers.length; i++){
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
    }
       
}
