class Solution {
    public int[] productExceptSelf(int[] nums) {
        int total = 1;
        int[] output = new int[nums.length];
        int numOfZero = 0;
        int zeroIdex = 0;

        for(int i = 0; i < nums.length; i++){

            if(numOfZero > 1) break;

            if(nums[i] == 0) {
                numOfZero++;
                zeroIdex = i;
                continue;
            }

            total *= nums[i];
        }

        if(numOfZero == 1){
            Arrays.fill(output, 0);
            output[zeroIdex] = total;
            return output;
        } else if(numOfZero > 1){
            Arrays.fill(output, 0);
            return output;
        }



        for(int i = 0; i < nums.length; i++){


            output[i] = total/nums[i];
        }

        return output;


    }
}  


// loop through nums[i] and get the total product 
// loop through each element in output, divide by total/nums[i]
// output final 


//case wther there is zero
// [1,2,0,3]
// [0,0,6,0]

// [1,2,0,3,0]
// [0,0,0,0,0]




