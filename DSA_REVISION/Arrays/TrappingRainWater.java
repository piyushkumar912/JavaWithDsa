public class TrappingRainWater {

    public static int TrappedRainWater(int height[]){
        int n = height.length;
        //Calculate left max boundary - In Array form
        int leftMax[] = new int[height.length];  
        leftMax[0]= height[0];
        for(int i = 1; i<n; i++){
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
        }

        //Calculate Right max boundary - In Array form 
        int rightMax[] = new int [height.length];
        rightMax[n-1] = height[n-1]; 
        for(int i = n-2; i >= 0; i--){
            rightMax[i]= Math.max(height[i], rightMax[i+1]);
        }

        int trappedWater = 0;
        //Loop
        for(int i = 0; i<n; i++){
            //WaterLevel = min(leftmax bound, rightmaxbound)
            int waterLevel = Math.min(leftMax[i],rightMax[i]);

            //Trapped Water = waterLevel - height[i]
            trappedWater += waterLevel - height[i];
        }
        return trappedWater;
    }
    public static void main (String args[]){
        int height[] = {4,2,0,6,3,2,5};
       System.out.println( TrappedRainWater(height));
    }
}




// public class TrappingRainWater {
//     public static int TrappedRainWater(int height[]){
//         int n = height.length;

//         int leftMax []= new int [height.length];
//         leftMax[0] = height[0];
//         for(int i = 1; i<n; i++){
//             leftMax[i] = Math.max(height[i] , leftMax[i-1]);
//         }

//         int rightMax [] = new int [height.length]; 
//         rightMax[n-1] = height[n-1];
//         for(int i = n-2; i>=0; i--){
//             rightMax[i] = Math.max(height[i], rightMax[i+1]);
//         }
//         int trappedWater = 0;
//         for(int i = 0; i<n; i++){
//             int waterLevel = Math.min(leftMax[i], rightMax[i]);
//             trappedWater += waterLevel-height[i];
//         }
//         return trappedWater;
//     }
//     public static void main(String[] args){
//         int height[] = {4,2,0,6,3,2,5};
//         System.out.println(TrappedRainWater(height));
//     }
// }