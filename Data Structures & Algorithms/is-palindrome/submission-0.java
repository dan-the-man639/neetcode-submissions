class Solution {
    public boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length()-1;
        String s2 = s.toLowerCase();

        while(left < right){
            
            //filter out
            if( !isAlphanumeric(s2.charAt(left))  ){
                left++;
                continue;
            }
            
            if( !isAlphanumeric(s2.charAt(right)) ){
                right--;
                continue;
            }

            //check correctness
            if(s2.charAt(left) != s2.charAt(right)){
                return false;
            } 

            left++;
            right--;
        }

        return true;

    }

    public boolean isAlphanumeric(char c){
        if( (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9') ){
            return true;
        } else {
            return false;
        }
    }
}



// left is 0, right is the end
// move left and right by 1 (skip space)
    // if same keep going
    // if not same, return false
    // if left >= right return true




// Input: "a car or a ca?"
// Output: true

