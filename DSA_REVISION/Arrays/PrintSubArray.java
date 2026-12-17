public class PrintSubArray {
    
        public static void SubArray(int numbers[]){
            int ts = 0;
            //For start
            for(int i=0; i<numbers.length; i++){
                int start = i;
                //for end
                for(int j=i; j<numbers.length; j++){
                    int end = j;
                    //for printing all subArray
                    for(int k=start; k<=end; k++){
                        System.out.print(numbers[k] + " ");
                    }
                    ts++;
                    System.out.println();
                }
                System.out.println();
            }
            System.out.println("Total SubArray: " + ts);
        }
        public static void main (String[] args){
        int numbers[] = {2,4,6,8,10};
        SubArray(numbers);
    }
    
}
