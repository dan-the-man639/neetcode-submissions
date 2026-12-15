class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        int[] encode = new int[26];
        HashMap<String, List<String>> groups = new HashMap<>();

        for(String i : strs){
            String id;
            Arrays.fill(encode, 0);//reset to 0

            for(char j : i.toCharArray()){
                encode[j - 97]++;
            }

            id = Arrays.toString(encode);
            groups.computeIfAbsent(id, k -> new ArrayList<>()).add(i);
        }

        List<List<String>> output = new ArrayList<>(groups.values());
        return output;
    }
}


//a 61

//O(n)
//for 0...n of strs O(nm)
    // encode string to a id of 26 string "00000...000"
    // store in table


// for 0..n of table row O(n)
    // output all the string in each row as an group






// n is # of element & m is length of max element
//O(nm)



// what data structure to store the cahractor counts
 // use an string of 26 length O(n)


//Group()
//Group(0..n/2)
//Group(n/2+1...n)
//check&merge(  )