class Solution {
    public boolean isAnagram(String s, String t) {
        int[] first = new int[26]; 
        int[] second = new int[26];

        for ( char i : s.toCharArray()){
            first[i - 97] += 1;
        }

        for ( char i : t.toCharArray()){
            second[i - 97] += 1;
        }


        if(Arrays.equals(first, second)) return true;

        return false;

    }
}



//array 1 & 2 of 25


// loop i = 0 -> s
    // array[s[i] - 97]++

// loop i = 0 -> t
    // array[t[i] - 97]++

// if array 1 == array 2
    //return true

// false