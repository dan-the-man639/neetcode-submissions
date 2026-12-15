class Solution:

    def encode(self, strs: List[str]) -> str:
        sentence = ""

        #for word in sentance
        for word in strs:
    
            #condense word 
            L = len(word)
            K = len(str(L))
            
            #append to encode text
            sentence = sentence + str(K) + str(L) + word
        
        return sentence 

    def decode(self, s: str) -> List[str]:
        sentance = []
        i = 0

        #for i to length of s
        while i < len(s):

            #use K to find the size of L
            K = int(s[i])
            L = int(s[i+1:i+K+1])

            # use L to extract substring 
            word = s[i+K+1 : i+K+L+1]
            
            # append substring(word) to sentance
            sentance.append(word)
            i = i+K+L+1
        
        return sentance





#kL
#k (1-3) digit of the size of sequence
#L (0-199)size of the sequence

#edge cases:
# AAAAAAA
# 15AAAAA13AAA
# 3199A..199....A11A.  max
# 10

# ["hi", "A...199...A", "", "john"]
# ["12hi3199A...A1014john"]



